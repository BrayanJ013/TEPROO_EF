package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import modelo.ArregloCliente;
import modelo.ArregloRecompensa;
import modelo.Canje;
import modelo.Cliente;
import modelo.Recompensa;

public class CanjeDAO {

	public List<Canje> listar(ArregloCliente clientes, ArregloRecompensa recompensas) {
		String sql = "SELECT id_canje, id_cliente, id_recompensa, fecha, puntos_usados FROM canje ORDER BY id_canje";
		List<Canje> lista = new ArrayList<Canje>();
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Cliente c = clientes.Buscar(rs.getInt("id_cliente"));
				Recompensa r = recompensas.Buscar(rs.getInt("id_recompensa"));
				if (c == null || r == null)
					continue;
				lista.add(new Canje(rs.getInt("id_canje"), c, r, rs.getObject("fecha", LocalDateTime.class),
						rs.getInt("puntos_usados")));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo leer los canjes.", e);
		}
		return lista;
	}

	/**
	 * Descuenta puntos al cliente, descuenta 1 de stock a la recompensa y guarda
	 * el canje, en una sola transacción. Devuelve el id del canje.
	 * Las condiciones "AND puntos >= ?" y "AND stock > 0" evitan saldos negativos
	 * aunque otra persona haya modificado los datos mientras tanto.
	 */
	public int registrar(Cliente cliente, Recompensa recompensa, LocalDateTime fecha) {
		String sqlPuntos = "UPDATE cliente SET puntos = puntos - ? WHERE id_cliente = ? AND puntos >= ?";
		String sqlStock = "UPDATE recompensa SET stock = stock - 1 WHERE id_recompensa = ? AND stock > 0";
		String sqlCanje = "INSERT INTO canje (id_cliente, id_recompensa, fecha, puntos_usados) VALUES (?,?,?,?)";

		Connection cn = null;
		try {
			cn = Conexion.obtener();
			cn.setAutoCommit(false);

			int costo = recompensa.getPuntosRequeridos();

			try (PreparedStatement ps = cn.prepareStatement(sqlPuntos)) {
				ps.setInt(1, costo);
				ps.setInt(2, cliente.getIdCliente());
				ps.setInt(3, costo);
				if (ps.executeUpdate() == 0)
					throw new DatosException("Puntos insuficientes en la base de datos.");
			}
			try (PreparedStatement ps = cn.prepareStatement(sqlStock)) {
				ps.setInt(1, recompensa.getIdRecompensa());
				if (ps.executeUpdate() == 0)
					throw new DatosException("La recompensa no tiene stock.");
			}

			int idCanje = 0;
			try (PreparedStatement ps = cn.prepareStatement(sqlCanje, Statement.RETURN_GENERATED_KEYS)) {
				ps.setInt(1, cliente.getIdCliente());
				ps.setInt(2, recompensa.getIdRecompensa());
				ps.setObject(3, fecha);
				ps.setInt(4, costo);
				ps.executeUpdate();
				try (ResultSet k = ps.getGeneratedKeys()) {
					if (k.next())
						idCanje = k.getInt(1);
				}
			}

			cn.commit();
			return idCanje;

		} catch (SQLException e) {
			deshacer(cn);
			throw new DatosException("No se pudo registrar el canje.", e);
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
