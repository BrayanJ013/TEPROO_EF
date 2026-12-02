package modelo;

/**
 * Datos compartidos por todas las ventanas.
 * Antes de abrir cualquier ventana hay que llamar a Datos.cargar(), que lee
 * todo desde MySQL (el orden importa: compras y canjes necesitan que clientes,
 * productos y recompensas ya estén cargados).
 */
public class Datos {
	public static ArregloCliente clientes;
	public static ArregloProducto productos;
	public static ArregloRecompensa recompensas;
	public static ArregloCompra compras;
	public static ArregloCanje canjes;

	public static void cargar() {
		clientes = new ArregloCliente();
		productos = new ArregloProducto();
		recompensas = new ArregloRecompensa();
		compras = new ArregloCompra(clientes, productos);
		canjes = new ArregloCanje(clientes, recompensas);
	}
}
