package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import dao.DatosException;
import modelo.Datos;
import modelo.DetalleCompra;
import modelo.Producto;

public class GuiProducto extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JPanel pnlDatos;
	private JTextField txtCodigo;
	private JTextField txtNom;
	private JTextField txtPrecio;
	private JTextField txtStock;
	private JTable tblProducto;
	private JButton btnAgregar;
	private JButton btnModificar;
	private JButton btnEliminar;

	/**
	 * Create the dialog.
	 */
	public GuiProducto() {
		setTitle("Gestión de Productos");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(520, 405));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			pnlDatos = new JPanel();
			pnlDatos.setBorder(BorderFactory.createTitledBorder("Datos del producto"));
			pnlDatos.setBounds(10, 10, 500, 160);
			contentPanel.add(pnlDatos);
			pnlDatos.setLayout(null);
			{
				JLabel lblCodigo = new JLabel("Código:");
				lblCodigo.setBounds(15, 25, 90, 24);
				pnlDatos.add(lblCodigo);
			}
			{
				txtCodigo = new JTextField();
				txtCodigo.setBounds(110, 25, 210, 24);
				pnlDatos.add(txtCodigo);
				txtCodigo.setColumns(10);
			}
			{
				JLabel lblNombre = new JLabel("Nombre:");
				lblNombre.setBounds(15, 55, 90, 24);
				pnlDatos.add(lblNombre);
			}
			{
				JLabel lblPrecio = new JLabel("Precio (S/):");
				lblPrecio.setBounds(15, 85, 90, 24);
				pnlDatos.add(lblPrecio);
			}
			{
				JLabel lblStock = new JLabel("Stock:");
				lblStock.setBounds(15, 115, 90, 24);
				pnlDatos.add(lblStock);
			}
			{
				txtNom = new JTextField();
				txtNom.setBounds(110, 55, 210, 24);
				pnlDatos.add(txtNom);
				txtNom.setColumns(10);
			}
			{
				txtPrecio = new JTextField();
				txtPrecio.setBounds(110, 85, 210, 24);
				pnlDatos.add(txtPrecio);
				txtPrecio.setColumns(10);
			}
			{
				txtStock = new JTextField();
				txtStock.setBounds(110, 115, 210, 24);
				pnlDatos.add(txtStock);
				txtStock.setColumns(10);
			}
			{
				btnAgregar = new JButton("Agregar");
				btnAgregar.addActionListener(this);
				btnAgregar.setBounds(350, 53, 130, 28);
				pnlDatos.add(btnAgregar);
			}
			{
				btnModificar = new JButton("Modificar");
				btnModificar.addActionListener(this);
				btnModificar.setBounds(350, 83, 130, 28);
				pnlDatos.add(btnModificar);
			}
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(this);
				btnEliminar.setBounds(350, 120, 130, 28);
				pnlDatos.add(btnEliminar);
			}
		}
		{
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 180, 500, 215);
			contentPanel.add(scrollPane);
			{
				tblProducto = new JTable();
				tblProducto.setModel(new DefaultTableModel(
					new Object[][] {
					},
					new String[] {
						"ID", "Código", "Nombre", "Precio (S/)", "Stock"
					}
				));
				scrollPane.setViewportView(tblProducto);
			}
		}
		Estilo.tabla(tblProducto, 40, 80, 200, 100, 70);
		Estilo.centrar(tblProducto, 0, 1, 4);
		Estilo.derecha(tblProducto, 3);
		Estilo.limitar(txtCodigo, 10);
		Estilo.limitar(txtNom, 80);
		Estilo.cerrarConEsc(this);
		getRootPane().setDefaultButton(btnAgregar);
		tblProducto.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent ev) {
				if (!ev.getValueIsAdjusting())
					Mostrar_Datos();
			}
		});
		Listar_Productos();
		txtCodigo.setText(Datos.productos.SiguienteCodigo());
		pack();
		setResizable(false);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnAgregar) {
			do_btnAgregar_actionPerformed(e);
		}
	}
	/** Lee y valida los campos. Devuelve el producto listo, o null si algo está mal (ya avisó). */
	private Producto Leer_Validar() {
		String cod = txtCodigo.getText().trim().toUpperCase();
		String nom = txtNom.getText().trim();
		if (!cod.matches("[A-Z0-9\\-]{3,10}")) {
			Mostrar_Aviso("Ingrese un código de 3 a 10 caracteres (letras, números o guion). Ej: CAF-008");
			txtCodigo.requestFocus();
			return null;
		}
		if (nom.isEmpty()) {
			Mostrar_Aviso("Ingrese el nombre del producto.");
			txtNom.requestFocus();
			return null;
		}
		if (nom.matches(".*\\d.*")) {
			Mostrar_Aviso("No es posible ingresar números en el nombre del producto.");
			txtNom.requestFocus();
			return null;
		}
		if (!Estilo.nombreValido(nom)) {
			Mostrar_Aviso("El nombre del producto solo puede tener letras.");
			txtNom.requestFocus();
			return null;
		}
		double precio;
		int stock;
		try {
			precio = Estilo.aDecimal(txtPrecio.getText());
		} catch (NumberFormatException ex) {
			Mostrar_Aviso("El precio debe ser un número.");
			txtPrecio.requestFocus();
			return null;
		}
		if (precio <= 0 || precio >= 100000) {
			Mostrar_Aviso("El precio debe ser mayor que 0 y menor que 100000.");
			txtPrecio.requestFocus();
			return null;
		}
		try {
			stock = Integer.parseInt(txtStock.getText().trim());
		} catch (NumberFormatException ex) {
			Mostrar_Aviso("El stock debe ser un número entero.");
			txtStock.requestFocus();
			return null;
		}
		if (stock < 0) {
			Mostrar_Aviso("El stock no puede ser negativo.");
			txtStock.requestFocus();
			return null;
		}
		return new Producto(cod, nom, precio, stock);
	}

	/** Avisa y devuelve true si el código o el nombre ya los tiene OTRO producto. */
	private boolean Hay_Repetido(Producto p, Producto ignorar) {
		Producto dup = Datos.productos.BuscarCodigo(p.getCodigo());
		if (dup != null && dup != ignorar) {
			Mostrar_Aviso("Ya existe un producto con ese código.");
			txtCodigo.requestFocus();
			return true;
		}
		dup = Datos.productos.BuscarNombre(p.getNombre());
		if (dup != null && dup != ignorar) {
			Mostrar_Aviso("Este producto ya existe.");
			txtNom.requestFocus();
			return true;
		}
		return false;
	}

	protected void do_btnAgregar_actionPerformed(ActionEvent e) {
		Producto nuevo = Leer_Validar();
		if (nuevo == null || Hay_Repetido(nuevo, null))
			return;
		try {
			Datos.productos.Adicionar(nuevo);
			Mostrar_Info("Producto registrado.");
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Productos();
		Limpiar();
	}

	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		Producto sel = Producto_Seleccionado();
		if (sel == null) {
			Mostrar_Aviso("Seleccione un producto de la tabla para modificarlo.");
			return;
		}
		Producto nuevo = Leer_Validar();
		if (nuevo == null || Hay_Repetido(nuevo, sel))
			return;
		if (sel.getCodigo().equals(nuevo.getCodigo()) && sel.getNombre().equals(nuevo.getNombre())
				&& sel.getPrecio() == nuevo.getPrecio() && sel.getStock() == nuevo.getStock()) {
			Mostrar_Aviso("No hay cambios que guardar.");
			return;
		}
		try {
			Datos.productos.Actualizar(sel, nuevo.getCodigo(), nuevo.getNombre(), nuevo.getPrecio(),
					nuevo.getStock());
			Mostrar_Info("Producto actualizado.");
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Productos();
		Limpiar();
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		Producto p = Producto_Seleccionado();
		if (p == null) {
			Mostrar_Aviso("Seleccione un producto de la tabla.");
			return;
		}
		for (int i = 0; i < Datos.compras.Tamaño(); i++)
			for (DetalleCompra d : Datos.compras.Obtener(i).getDetalles())
				if (d.getProducto() == p) {
					Mostrar_Aviso("No se puede eliminar: el producto figura en compras registradas.");
					return;
				}
		if (Confirmar("¿Eliminar el producto " + p.getNombre() + "?")) {
			try {
				Datos.productos.Eliminar(p);
			} catch (DatosException ex) {
				Mostrar_Error(ex.getMessage());
				return;
			}
			Listar_Productos();
			Limpiar();
		}
	}
	private void Mostrar_Aviso(String t) {
		JOptionPane.showMessageDialog(this, t, "Aviso", JOptionPane.WARNING_MESSAGE);
	}
	private void Mostrar_Info(String t) {
		JOptionPane.showMessageDialog(this, t, "Información", JOptionPane.INFORMATION_MESSAGE);
	}
	private void Mostrar_Error(String t) {
		JOptionPane.showMessageDialog(this, t, "Error de base de datos", JOptionPane.ERROR_MESSAGE);
	}
	private boolean Confirmar(String t) {
		return JOptionPane.showConfirmDialog(this, t, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	private void Imprimir(Object[] fila) {
		DefaultTableModel m = (DefaultTableModel) tblProducto.getModel();
		m.addRow(fila);
	}
	private void Listar_Productos() {
		DefaultTableModel m = (DefaultTableModel) tblProducto.getModel();
		m.setRowCount(0);
		for (int i = 0; i < Datos.productos.Tamaño(); i++) {
			Producto p = Datos.productos.Obtener(i);
			Imprimir(new Object[] { p.getIdProducto(), p.getCodigo(), p.getNombre(), Estilo.dinero(p.getPrecio()), p.getStock() });
		}
	}
	private Producto Producto_Seleccionado() {
		int fila = tblProducto.getSelectedRow();
		if (fila < 0)
			return null;
		return Datos.productos.Buscar((Integer) tblProducto.getValueAt(fila, 0));
	}
	private void Mostrar_Datos() {
		Producto p = Producto_Seleccionado();
		if (p == null)
			return;
		txtCodigo.setText(p.getCodigo());
		txtNom.setText(p.getNombre());
		txtPrecio.setText(Estilo.dinero(p.getPrecio()));
		txtStock.setText(String.valueOf(p.getStock()));
	}
	private void Limpiar() {
		txtCodigo.setText(Datos.productos.SiguienteCodigo());
		txtNom.setText("");
		txtPrecio.setText("");
		txtStock.setText("");
		tblProducto.clearSelection();
		txtCodigo.requestFocus();
	}
}
