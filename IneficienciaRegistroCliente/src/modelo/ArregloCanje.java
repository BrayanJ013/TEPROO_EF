package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

import dao.CanjeDAO;

public class ArregloCanje {
	private final ArrayList<Canje> can = new ArrayList<Canje>();
	private final CanjeDAO dao = new CanjeDAO();

	/** Carga los canjes guardados; necesita clientes y recompensas ya cargados. */
	public ArregloCanje(ArregloCliente clientes, ArregloRecompensa recompensas) {
		can.addAll(dao.listar(clientes, recompensas));
	}

	/**
	 * Realiza el canje: en MySQL descuenta puntos y stock y guarda el canje (una
	 * transacción). Solo si todo salió bien se actualiza la memoria.
	 */
	public Canje Canjear(Cliente c, Recompensa r) {
		LocalDateTime ahora = LocalDateTime.now();
		int id = dao.registrar(c, r, ahora);
		Canje canje = new Canje(id, c, r, ahora);
		c.setPuntos(c.getPuntos() - r.getPuntosRequeridos());
		r.setStock(r.getStock() - 1);
		can.add(canje);
		return canje;
	}

	public int Tamaño() {
		return can.size();
	}

	public Canje Obtener(int pos) {
		return can.get(pos);
	}

	public Canje Buscar(int id) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getIdCanje() == id)
				return Obtener(i);
		}
		return null;
	}

	public boolean TieneCanjes(Cliente c) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getCliente() == c)
				return true;
		}
		return false;
	}
}
