package modelo;

import java.util.ArrayList;

import dao.CompraDAO;

public class ArregloCompra {
	private final ArrayList<Compra> com = new ArrayList<Compra>();
	private final CompraDAO dao = new CompraDAO();

	/** Carga las compras guardadas; necesita clientes y productos ya cargados. */
	public ArregloCompra(ArregloCliente clientes, ArregloProducto productos) {
		com.addAll(dao.listar(clientes, productos));
	}

	/**
	 * Registra la compra en MySQL (compra + detalles + stock + puntos, en una
	 * transacción). Solo si todo salió bien se actualizan los objetos en memoria.
	 */
	public void Adicionar(Compra x) {
		dao.registrar(x);
		for (DetalleCompra d : x.getDetalles()) {
			Producto p = d.getProducto();
			p.setStock(p.getStock() - d.getCantidad());
		}
		Cliente c = x.getCliente();
		c.setPuntos(c.getPuntos() + x.getPuntosGanados());
		com.add(x);
	}

	public int Tamaño() {
		return com.size();
	}

	public Compra Obtener(int pos) {
		return com.get(pos);
	}

	public Compra Buscar(int id) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getIdCompra() == id)
				return Obtener(i);
		}
		return null;
	}

	public boolean TieneCompras(Cliente c) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getCliente() == c)
				return true;
		}
		return false;
	}

	public double ImporteTotal() {
		double suma = 0;
		for (int i = 0; i < Tamaño(); i++) {
			suma += Obtener(i).getTotal();
		}
		return suma;
	}
}
