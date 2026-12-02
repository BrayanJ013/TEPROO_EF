package modelo;

public class Cliente {
	private int idCliente, puntos;
	private String dni, nombres, apellidos, telefono, email;

	public Cliente(int idCliente, int puntos, String dni, String nombres, String apellidos, String telefono,
			String email) {
		this.idCliente = idCliente;
		this.puntos = puntos;
		this.dni = dni;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.email = email;
	}

	public Cliente(String dni, String nombres, String apellidos, String telefono, String email) {
		this(0, 0, dni, nombres, apellidos, telefono, email);
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getPuntos() {
		return puntos;
	}

	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String NombreCompleto() {
		return nombres + " " + apellidos;
	}

	public String DatosCliente() {

		return idCliente +" - "+ dni + " - "+NombreCompleto()+ " - "+ telefono;
	}

	public String toString() {

		return NombreCompleto()
				+ " (" + dni + ")";
	}
}