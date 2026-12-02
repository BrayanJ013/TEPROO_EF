package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

	/**
	 * Valida usuario y contraseña. La clave se guarda como SHA-256 en MySQL,
	 * por eso la comparación se hace con SHA2(?,256).
	 * Devuelve el nombre del usuario si es correcto, o null si no coincide.
	 */
	public String validar(String usuario, String clave) {
		String sql = "SELECT nombre FROM usuario WHERE usuario=? AND clave=SHA2(?,256)";
		try (Connection cn = Conexion.obtener(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, usuario);
			ps.setString(2, clave);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getString("nombre") : null;
			}
		} catch (SQLException e) {
			throw new DatosException("No se pudo validar el usuario.", e);
		}
	}
}
