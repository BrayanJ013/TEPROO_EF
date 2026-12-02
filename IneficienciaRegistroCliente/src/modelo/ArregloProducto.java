package modelo;

import java.util.ArrayList;

import dao.ProductoDAO;

public class ArregloProducto {
	private final ArrayList<Producto> pro = new ArrayList<Producto>();
	private final ProductoDAO dao = new ProductoDAO();

	/** Carga los productos guardados en MySQL. */
	public ArregloProducto() {
		pro.addAll(dao.listar());
	}

	public void Adicionar(Producto x) {
		dao.insertar(x);
		pro.add(x);
	}

	/** Primero guarda en MySQL; solo si no falla, cambia el objeto en memoria. */
	public void Actualizar(Producto x, String codigo, String nombre, double precio, int stock) {
		dao.actualizar(new Producto(x.getIdProducto(), codigo, nombre, precio, stock));
		x.setCodigo(codigo);
		x.setNombre(nombre);
		x.setPrecio(precio);
		x.setStock(stock);
	}

	public int Tamaño() {
		return pro.size();
	}

	public Producto Obtener(int pos) {
		return pro.get(pos);
	}

	public Producto Buscar(int id) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getIdProducto() == id)
				return Obtener(i);
		}
		return null;
	}

	public Producto BuscarCodigo(String cod) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getCodigo().equalsIgnoreCase(cod))
				return Obtener(i);
		}
		return null;
	}

	/** Sugiere el siguiente código libre con el formato CAF-001, CAF-002... */
	public String SiguienteCodigo() {
		int n = Tamaño() + 1;
		String cod = String.format("CAF-%03d", n);
		while (BuscarCodigo(cod) != null) {
			n++;
			cod = String.format("CAF-%03d", n);
		}
		return cod;
	}

	public Producto BuscarNombre(String nom) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getNombre().equalsIgnoreCase(nom))
				return Obtener(i);
		}
		return null;
	}

	public void Eliminar(Producto x) {
		dao.eliminar(x.getIdProducto());
		pro.remove(x);
	}
}
