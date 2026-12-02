package modelo;

import java.util.ArrayList;

import dao.RecompensaDAO;

public class ArregloRecompensa {
	private final ArrayList<Recompensa> rec = new ArrayList<Recompensa>();
	private final RecompensaDAO dao = new RecompensaDAO();

	/** Carga las recompensas guardadas en MySQL. */
	public ArregloRecompensa() {
		rec.addAll(dao.listar());
	}

	public void Adicionar(Recompensa x) {
		dao.insertar(x);
		rec.add(x);
	}

	/** Primero guarda en MySQL; solo si no falla, cambia el objeto en memoria. */
	public void Actualizar(Recompensa x, String nombre, int puntosRequeridos, int stock) {
		dao.actualizar(new Recompensa(x.getIdRecompensa(), nombre, puntosRequeridos, stock));
		x.setNombre(nombre);
		x.setPuntosRequeridos(puntosRequeridos);
		x.setStock(stock);
	}

	public int Tamaño() {
		return rec.size();
	}

	public Recompensa Obtener(int pos) {
		return rec.get(pos);
	}

	public Recompensa Buscar(int id) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getIdRecompensa() == id)
				return Obtener(i);
		}
		return null;
	}

	public Recompensa BuscarNombre(String nom) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getNombre().equalsIgnoreCase(nom))
				return Obtener(i);
		}
		return null;
	}

	public void Eliminar(Recompensa x) {
		dao.eliminar(x.getIdRecompensa());
		rec.remove(x);
	}

	public boolean Existe(String nombre) {
		return BuscarNombre(nombre) != null;
	}
}
