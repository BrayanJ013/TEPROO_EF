package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import modelo.ArregloCliente;
import modelo.ArregloProducto;
import modelo.Cliente;
import modelo.Compra;
import modelo.DetalleCompra;
import modelo.Producto;

public class CompraDAO {

	/**
	 * Lee todas las compras con sus detalles, enlazándolas con los clientes y
	 * productos que ya están cargados en memoria.
	 */
	public List<Compra> listar(ArregloCliente clientes, ArregloProducto productos) {
		String sqlCompras = "SELECT id_compra, id_cliente, fecha, puntos_ganados FROM compra ORDER BY id_compra";
		String sqlDetalles = "SELECT id_compra, id_producto, cantidad, precio_unitario "
				+ "FROM detalle_compra ORDER BY id_detalle";

		Map<Integer, Compra> porId = new LinkedHashMap<Integer, Compra>();
		Map<Integer, Integer> puntosGuardados = new HashMap<Integer, Integer>();

		try (Connection cn = Conexion.obtener()) {
			try (PreparedStatement ps = cn.prepareStatement(sqlCompras); ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Cliente cli = clientes.Buscar(rs.getInt("id_cliente"));
					if (cli == null)
						continue;
					Compra c = new Compra(cli);
					c.setIdCompra(rs.getInt("id_compra"));
					c.setFecha(rs.getObject("fecha", LocalDateTime.class));
					porId.put(c.getIdCompra(), c);
					puntosGuardados.put(c.getIdCompra(), rs.getInt("puntos_ganados"));
				}
			}
			try (PreparedStatement ps = cn.prepareStatement(sqlDetalles); ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Compra c = porId.get(rs.getInt("id_compra"));
					Producto p = productos.Buscar(rs.getInt("id_producto"));
					if (c == null || p == null)
						continue;
					c.agregarDetalle(new DetalleCompra(p, rs.getInt("cantidad"), rs.getDouble("precio_unitario")));
				}
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo leer las compras.", e);
		}

		// agregarDetalle recalcula los puntos; se restauran los que se otorgaron ese día
		for (Compra c : porId.values())
			c.setPuntosGanados(puntosGuardados.get(c.getIdCompra()));

		return new ArrayList<Compra>(porId.values());
	}

	/**
	 * Guarda la compra, sus detalles, descuenta el stock y suma los puntos al
	 * cliente, todo en UNA transacción: si algo falla no se guarda nada.
	 */
	public void registrar(Compra compra) {
		String sqlCompra = "INSERT INTO compra (id_cliente, fecha, total, puntos_ganados) VALUES (?,?,?,?)";
		String sqlDetalle = "INSERT INTO detalle_compra (id_compra, id_producto, cantidad, precio_unitario) "
				+ "VALUES (?,?,?,?)";
		String sqlStock = "UPDATE producto SET stock = stock - ? WHERE id_producto = ? AND stock >= ?";
		String sqlPuntos = "UPDATE cliente SET puntos = puntos + ? WHERE id_cliente = ?";

		Connection cn = null;
		try {
			cn = Conexion.obtener();
			cn.setAutoCommit(false);

			int idCompra = 0;
			try (PreparedStatement ps = cn.prepareStatement(sqlCompra, Statement.RETURN_GENERATED_KEYS)) {
				ps.setInt(1, compra.getCliente().getIdCliente());
				ps.setObject(2, compra.getFecha());
				ps.setBigDecimal(3, Conexion.dinero(compra.getTotal()));
				ps.setInt(4, compra.getPuntosGanados());
				ps.executeUpdate();
				try (ResultSet k = ps.getGeneratedKeys()) {
					if (k.next())
						idCompra = k.getInt(1);
				}
			}

			for (DetalleCompra d : compra.getDetalles()) {
				try (PreparedStatement ps = cn.prepareStatement(sqlStock)) {
					ps.setInt(1, d.getCantidad());
					ps.setInt(2, d.getProducto().getIdProducto());
					ps.setInt(3, d.getCantidad());
					if (ps.executeUpdate() == 0)
						throw new DatosException("Stock insuficiente de " + d.getProducto().getNombre() + ".");
				}
				try (PreparedStatement ps = cn.prepareStatement(sqlDetalle)) {
					ps.setInt(1, idCompra);
					ps.setInt(2, d.getProducto().getIdProducto());
					ps.setInt(3, d.getCantidad());
					ps.setBigDecimal(4, Conexion.dinero(d.getPrecioUnitario()));
					ps.executeUpdate();
				}
			}

			try (PreparedStatement ps = cn.prepareStatement(sqlPuntos)) {
				ps.setInt(1, compra.getPuntosGanados());
				ps.setInt(2, compra.getCliente().getIdCliente());
				ps.executeUpdate();
			}

			cn.commit();
			compra.setIdCompra(idCompra);

		} catch (SQLException e) {
			deshacer(cn);
			throw new DatosException("No se pudo registrar la compra.", e);
		} catch (RuntimeException e) {
			deshacer(cn);
			throw e;
		} finally {
			cerrar(cn);
		}
	}

	private static void deshacer(Connection cn) {
		try {
			if (cn != null)
				cn.rollback();
		} catch (SQLException ignorado) {
		}
	}

	private static void cerrar(Connection cn) {
		try {
			if (cn != null)
				cn.close();
		} catch (SQLException ignorado) {
		}
	}
}
