package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Compra {

	/** Regla del programa: 1 punto por cada S/ 5 de compra. */
	public static final int SOLES_POR_PUNTO = 5;

	private int idCompra, puntosGanados;
	private Cliente cliente;
	private LocalDateTime fecha;
	private double total;
	private List<DetalleCompra> detalles;

	public Compra(Cliente cliente) {
		this.cliente = cliente;
		this.fecha = LocalDateTime.now();

		detalles = new ArrayList<DetalleCompra>();
		total = 0;
		puntosGanados = 0;
	}

	public int getIdCompra() {
		return idCompra;
	}

	public void setIdCompra(int idCompra) {
		this.idCompra = idCompra;
	}

	public int getPuntosGanados() {
		return puntosGanados;
	}

	public void setPuntosGanados(int puntosGanados) {
		this.puntosGanados = puntosGanados;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public double getTotal() {
		return total;
	}

	public List<DetalleCompra> getDetalles() {
		return detalles;
	}

	public void agregarDetalle(DetalleCompra detalle) {

		detalles.add(detalle);

		total += detalle.getSubtotal();

		puntosGanados = CalcularPuntos(total);
	}

	/**
	 * 1 punto por cada S/ 5. Se trabaja en céntimos enteros para evitar errores
	 * de redondeo de double (por ejemplo 14.999999 en vez de 15.00).
	 */
	public static int CalcularPuntos(double total) {
		long centimos = Math.round(total * 100);
		return (int) (centimos / (SOLES_POR_PUNTO * 100L));
	}
}
