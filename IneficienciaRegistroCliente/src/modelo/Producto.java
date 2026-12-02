package modelo;

public class Producto {
    private int idProducto;
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto() {
    }

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Producto(int idProducto, String codigo, String nombre, double precio, int stock) {
        this(codigo, nombre, precio, stock);
        this.idProducto = idProducto;
    }
 
    public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
	public String DatosProducto() {
		return idProducto+" - " +codigo+" - " +nombre+" - S/ "+precio+" - Stock: "+stock;
	}

	public String toString() {
        return codigo + " - " + nombre + " - S/ " + String.format("%.2f", precio);
    }
}
