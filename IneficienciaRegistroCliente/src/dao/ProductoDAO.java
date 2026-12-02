package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Producto;

public class ProductoDAO {

	public List<Producto> listar() {
		String sql = "SELECT id_producto, codigo, nombre, precio, stock FROM producto ORDER BY id_producto";
		List<Producto> lista = new ArrayList<Producto>();
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(new Producto(rs.getInt("id_producto"), rs.getString("codigo"), rs.getString("nombre"), rs.getDouble("precio"),
						rs.getInt("stock")));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo leer los productos.", e);
		}
		return lista;
	}

	public void insertar(Producto p) {
		String sql = "INSERT INTO producto (codigo, nombre, precio, stock) VALUES (?,?,?,?)";
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, p.getCodigo());
			ps.setString(2, p.getNombre());
			ps.setBigDecimal(3, Conexion.dinero(p.getPrecio()));
			ps.setInt(4, p.getStock());
			ps.executeUpdate();
			try (ResultSet k = ps.getGeneratedKeys()) {
				if (k.next())
					p.setIdProducto(k.getInt(1));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo registrar el producto.", e);
		}
	}

	public void actualizar(Producto p) {
		String sql = "UPDATE producto SET codigo=?, nombre=?, precio=?, stock=? WHERE id_producto=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, p.getCodigo());
			ps.setString(2, p.getNombre());
			ps.setBigDecimal(3, Conexion.dinero(p.getPrecio()));
			ps.setInt(4, p.getStock());
			ps.setInt(5, p.getIdProducto());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo actualizar el producto.", e);
		}
	}

	public void eliminar(int idProducto) {
		String sql = "DELETE FROM producto WHERE id_producto=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setInt(1, idProducto);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo eliminar el producto.", e);
		}
	}
}
