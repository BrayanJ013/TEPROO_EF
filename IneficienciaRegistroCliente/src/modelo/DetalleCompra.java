package modelo;

public class DetalleCompra {
	private Producto producto;
	private int cantidad;
	private double precioUnitario;

	public DetalleCompra(Producto producto, int cantidad, double precioUnitario) {
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}

	// Sobrecarga: toma el precio actual del producto
	public DetalleCompra(Producto producto, int cantidad) {
		this(producto, cantidad, producto.getPrecio());
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public double getSubtotal() {
		return cantidad * precioUnitario;
	}
}
