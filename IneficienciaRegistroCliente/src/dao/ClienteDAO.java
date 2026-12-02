package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Cliente;

public class ClienteDAO {

	public List<Cliente> listar() {
		String sql = "SELECT id_cliente, dni, nombres, apellidos, telefono, email, puntos "
				+ "FROM cliente ORDER BY id_cliente";
		List<Cliente> lista = new ArrayList<Cliente>();
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(new Cliente(rs.getInt("id_cliente"), rs.getInt("puntos"), rs.getString("dni"),
						rs.getString("nombres"), rs.getString("apellidos"), rs.getString("telefono"),
						rs.getString("email")));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo leer los clientes.", e);
		}
		return lista;
	}

	/** Inserta el cliente y le asigna el id generado por MySQL. */
	public void insertar(Cliente c) {
		String sql = "INSERT INTO cliente (dni, nombres, apellidos, telefono, email, puntos) VALUES (?,?,?,?,?,?)";
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, c.getDni());
			ps.setString(2, c.getNombres());
			ps.setString(3, c.getApellidos());
			ps.setString(4, c.getTelefono());
			ps.setString(5, c.getEmail());
			ps.setInt(6, c.getPuntos());
			ps.executeUpdate();
			try (ResultSet k = ps.getGeneratedKeys()) {
				if (k.next())
					c.setIdCliente(k.getInt(1));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo registrar el cliente.", e);
		}
	}

	public void actualizar(Cliente c) {
		String sql = "UPDATE cliente SET dni=?, nombres=?, apellidos=?, telefono=?, email=? WHERE id_cliente=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, c.getDni());
			ps.setString(2, c.getNombres());
			ps.setString(3, c.getApellidos());
			ps.setString(4, c.getTelefono());
			ps.setString(5, c.getEmail());
			ps.setInt(6, c.getIdCliente());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo actualizar el cliente.", e);
		}
	}

	public void eliminar(int idCliente) {
		String sql = "DELETE FROM cliente WHERE id_cliente=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setInt(1, idCliente);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo eliminar el cliente.", e);
		}
	}
}
