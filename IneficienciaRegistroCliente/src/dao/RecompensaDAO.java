package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Recompensa;

public class RecompensaDAO {

	public List<Recompensa> listar() {
		String sql = "SELECT id_recompensa, nombre, puntos_requeridos, stock FROM recompensa ORDER BY id_recompensa";
		List<Recompensa> lista = new ArrayList<Recompensa>();
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(new Recompensa(rs.getInt("id_recompensa"), rs.getString("nombre"),
						rs.getInt("puntos_requeridos"), rs.getInt("stock")));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo leer las recompensas.", e);
		}
		return lista;
	}

	public void insertar(Recompensa r) {
		String sql = "INSERT INTO recompensa (nombre, puntos_requeridos, stock) VALUES (?,?,?)";
		try (Connection cn = Conexion.obtener();
				PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, r.getNombre());
			ps.setInt(2, r.getPuntosRequeridos());
			ps.setInt(3, r.getStock());
			ps.executeUpdate();
			try (ResultSet k = ps.getGeneratedKeys()) {
				if (k.next())
					r.setIdRecompensa(k.getInt(1));
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo registrar la recompensa.", e);
		}
	}

	public void actualizar(Recompensa r) {
		String sql = "UPDATE recompensa SET nombre=?, puntos_requeridos=?, stock=? WHERE id_recompensa=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, r.getNombre());
			ps.setInt(2, r.getPuntosRequeridos());
			ps.setInt(3, r.getStock());
			ps.setInt(4, r.getIdRecompensa());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo actualizar la recompensa.", e);
		}
	}

	public void eliminar(int idRecompensa) {
		String sql = "DELETE FROM recompensa WHERE id_recompensa=?";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setInt(1, idRecompensa);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new DatosException("No se pudo eliminar la recompensa.", e);
		}
	}
}
