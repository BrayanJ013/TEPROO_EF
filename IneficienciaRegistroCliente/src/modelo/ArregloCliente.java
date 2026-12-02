package modelo;

import java.util.ArrayList;

import dao.ClienteDAO;

public class ArregloCliente {
	private final ArrayList<Cliente> cli = new ArrayList<Cliente>();
	private final ClienteDAO dao = new ClienteDAO();

	/** Carga los clientes guardados en MySQL. */
	public ArregloCliente() {
		cli.addAll(dao.listar());
	}

	/** Guarda en MySQL (que asigna el id) y luego agrega a la lista en memoria. */
	public void Adicionar(Cliente x) {
		dao.insertar(x);
		cli.add(x);
	}

	/** Primero guarda en MySQL; solo si no falla, cambia el objeto en memoria. */
	public void Actualizar(Cliente x, String dni, String nombres, String apellidos, String telefono, String email) {
		Cliente nuevo = new Cliente(x.getIdCliente(), x.getPuntos(), dni, nombres, apellidos, telefono, email);
		dao.actualizar(nuevo);
		x.setDni(dni);
		x.setNombres(nombres);
		x.setApellidos(apellidos);
		x.setTelefono(telefono);
		x.setEmail(email);
	}

	public int Tamaño() {
		return cli.size();
	}

	public Cliente Obtener(int pos) {
		return cli.get(pos);
	}

	public Cliente Buscar(int id) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getIdCliente() == id)
				return Obtener(i);
		}
		return null;
	}

	public Cliente BuscarDni(String dni) {
		for (int i = 0; i < Tamaño(); i++) {
			if (Obtener(i).getDni().equals(dni))
				return Obtener(i);
		}
		return null;
	}

	/** Busca un cliente con los mismos nombres y apellidos (sin distinguir mayúsculas). */
	public Cliente BuscarNombreCompleto(String nombres, String apellidos) {
		for (int i = 0; i < Tamaño(); i++) {
			Cliente c = Obtener(i);
			if (c.getNombres().equalsIgnoreCase(nombres) && c.getApellidos().equalsIgnoreCase(apellidos))
				return c;
		}
		return null;
	}

	public boolean ExisteDni(String dni) {
		return BuscarDni(dni) != null;
	}

	public void Eliminar(Cliente x) {
		dao.eliminar(x.getIdCliente());
		cli.remove(x);
	}
}
