package dao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Punto único de conexión a MySQL.
 * Si cambias de usuario, clave o puerto, solo edita las constantes de abajo.
 */
public class Conexion {

	// ================== CONFIGURA AQUÍ TU MYSQL ==================
	private static final String HOST = "localhost";
	private static final String PUERTO = "3306";
	private static final String BASE_DATOS = "cafeteria_puntos";
	private static final String USUARIO = "root";
	private static final String CLAVE = "mysql015346"; // <-- escribe aquí la contraseña de tu MySQL
	// =============================================================

	private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
			+ "?characterEncoding=UTF-8&sslMode=DISABLED&allowPublicKeyRetrieval=true";

	private Conexion() {
	}

	/** Abre una conexión nueva. Quien la use debe cerrarla (try-with-resources). */
	public static Connection obtener() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, CLAVE);
	}

	/** Verifica que se pueda conectar. Lanza SQLException si no. */
	public static void probar() throws SQLException {
		try (Connection cn = obtener()) {
			// si llega aquí, la conexión funciona
		}
	}

	/** Convierte un double en un monto con 2 decimales exactos para DECIMAL(x,2). */
	static BigDecimal dinero(double valor) {
		return BigDecimal.valueOf(valor).setScale(2, RoundingMode.HALF_UP);
	}

	/**
	 * Arma un mensaje entendible para el usuario cuando falla la conexión,
	 * con la causa probable y qué revisar.
	 */
	public static String explicar(Throwable error) {
		Throwable raiz = error;
		while (raiz.getCause() != null && raiz.getCause() != raiz)
			raiz = raiz.getCause();
		String detalle = String.valueOf(raiz.getMessage());
		String txt = detalle.toLowerCase();

		String ayuda;
		if (txt.contains("no suitable driver") || raiz instanceof ClassNotFoundException)
			ayuda = "Falta el driver de MySQL. Agrega mysql-connector-j-X.X.X.jar al Build Path del proyecto.";
		else if (txt.contains("access denied"))
			ayuda = "Usuario o contraseña incorrectos. Revisa USUARIO y CLAVE en dao/Conexion.java.";
		else if (txt.contains("unknown database"))
			ayuda = "La base de datos '" + BASE_DATOS + "' no existe. Ejecuta sql/cafeteria_puntos.sql en MySQL.";
		else if (txt.contains("doesn't exist"))
			ayuda = "Faltan tablas. Ejecuta completo el script sql/cafeteria_puntos.sql en MySQL.";
		else if (txt.contains("communications link failure") || txt.contains("connection refused"))
			ayuda = "No se pudo llegar al servidor MySQL. Verifica que esté iniciado y que el puerto (" + PUERTO
					+ ") sea el correcto.";
		else
			ayuda = "Revisa la configuración en dao/Conexion.java y que MySQL esté iniciado.";

		return ayuda + "\n\nDetalle técnico:\n" + detalle;
	}
}
