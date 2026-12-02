package modelo;

public class Recompensa {
	private int idRecompensa, puntosRequeridos, stock;
	private String nombre;

	// Recompensa nueva (sin id)
	public Recompensa(String nombre, int puntosRequeridos, int stock) {
		this.nombre = nombre;
		this.puntosRequeridos = puntosRequeridos;
		this.stock = stock;
	}

	// Recompensa leída de la base de datos
	public Recompensa(int idRecompensa, String nombre, int puntosRequeridos, int stock) {
		this(nombre, puntosRequeridos, stock);
		this.idRecompensa = idRecompensa;
	}

	public int getIdRecompensa() {
		return idRecompensa;
	}

	public void setIdRecompensa(int idRecompensa) {
		this.idRecompensa = idRecompensa;
	}

	public int getPuntosRequeridos() {
		return puntosRequeridos;
	}

	public void setPuntosRequeridos(int puntosRequeridos) {
		this.puntosRequeridos = puntosRequeridos;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String DatosRecompensa() {
		return idRecompensa+ " - "+nombre+" - "+puntosRequeridos+" puntos - Stock : "+stock;
	
	}

	public String toString() {
		return nombre + " (" + puntosRequeridos + " pts)";
	}
}
