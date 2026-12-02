package dao;

/**
 * Error al leer o guardar datos en la base de datos.
 * Es "unchecked" para no obligar a poner try/catch en todos lados;
 * las ventanas la atrapan y muestran el mensaje al usuario.
 */
public class DatosException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public DatosException(String mensaje) {
		super(mensaje);
	}

	public DatosException(String mensaje, Throwable causa) {
		super(mensaje + "\n" + causa.getMessage(), causa);
	}
}
