package modelo;

import java.time.LocalDateTime;

public class Canje {
	private int idCanje;
	private int puntosUsados;

	private Cliente cliente;
	private Recompensa recompensa;

	private LocalDateTime fecha;

	/** Canje nuevo: usa los puntos que pide la recompensa en este momento. */
	public Canje(int idCanje, Cliente cliente, Recompensa recompensa, LocalDateTime fecha) {
		this(idCanje, cliente, recompensa, fecha, recompensa.getPuntosRequeridos());
	}

	/**
	 * Canje leído de la base de datos: conserva los puntos que se descontaron
	 * ese día, aunque luego la recompensa cambie de costo.
	 */
	public Canje(int idCanje, Cliente cliente, Recompensa recompensa, LocalDateTime fecha, int puntosUsados) {
		this.idCanje = idCanje;
		this.cliente = cliente;
		this.recompensa = recompensa;
		this.fecha = fecha;
		this.puntosUsados = puntosUsados;
	}

	public int getIdCanje() {
		return idCanje;
	}

	public int getPuntosUsados() {
		return puntosUsados;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Recompensa getRecompensa() {
		return recompensa;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public String DatosCanje() {
		return idCanje + " - " + cliente.NombreCompleto() + " - " + recompensa.getNombre() + " - " + puntosUsados
				+ " puntos";
	}

	@Override
	public String toString() {
		return idCanje + " - " + recompensa.getNombre();
	}
}
