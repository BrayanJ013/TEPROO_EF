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
import modelo.Cliente;
import modelo.Datos;

public class GuiCliente extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JPanel pnlDatos;
	private JLabel lblDNI;
	private JLabel lblNombres;
	private JLabel lblApellidos;
	private JLabel lbltele;
	private JLabel lblEmail;
	private JLabel lblAyudaDni;
	private JLabel lblAyudaTel;
	private JLabel lblAyudaEmail;
	private JTextField txtDNI;
	private JTextField txtNombres;
	private JTextField txtApellidos;
	private JTextField txtEmail;
	private JTextField txtTelefono;
	private JScrollPane scrollPane;
	private JTable tblCliente;
	private JButton btnAgregar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnBuscar;

	/**
	 * Create the dialog.
	 */
	public GuiCliente() {
		setTitle("Gestión de Clientes");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(690, 425));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			pnlDatos = new JPanel();
			pnlDatos.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));
			pnlDatos.setBounds(10, 10, 670, 185);
			contentPanel.add(pnlDatos);
			pnlDatos.setLayout(null);
			{
				lblDNI = new JLabel("DNI:");
				lblDNI.setBounds(15, 25, 90, 24);
				pnlDatos.add(lblDNI);
			}
			{
				lblNombres = new JLabel("Nombres:");
				lblNombres.setBounds(15, 55, 90, 24);
				pnlDatos.add(lblNombres);
			}
			{
				lblApellidos = new JLabel("Apellidos:");
				lblApellidos.setBounds(15, 85, 90, 24);
				pnlDatos.add(lblApellidos);
			}
			{
				lbltele = new JLabel("Teléfono:");
				lbltele.setBounds(15, 115, 90, 24);
				pnlDatos.add(lbltele);
			}
			{
				lblEmail = new JLabel("Email:");
				lblEmail.setBounds(15, 145, 90, 24);
				pnlDatos.add(lblEmail);
			}
			{
				txtDNI = new JTextField();
				txtDNI.setBounds(110, 25, 250, 24);
				pnlDatos.add(txtDNI);
				txtDNI.setColumns(10);
			}
			{
				txtNombres = new JTextField();
				txtNombres.setBounds(110, 55, 250, 24);
				pnlDatos.add(txtNombres);
				txtNombres.setColumns(10);
			}
			{
				txtApellidos = new JTextField();
				txtApellidos.setBounds(110, 85, 250, 24);
				pnlDatos.add(txtApellidos);
				txtApellidos.setColumns(10);
			}
			{
				txtTelefono = new JTextField();
				txtTelefono.setBounds(110, 115, 250, 24);
				pnlDatos.add(txtTelefono);
				txtTelefono.setColumns(10);
			}
			{
				txtEmail = new JTextField();
				txtEmail.setBounds(110, 145, 250, 24);
				pnlDatos.add(txtEmail);
				txtEmail.setColumns(10);
			}
			{
				lblAyudaDni = new JLabel("8 dígitos");
				lblAyudaDni.setBounds(370, 25, 120, 24);
				pnlDatos.add(lblAyudaDni);
			}
			{
				lblAyudaTel = new JLabel("Empieza con 9 (opcional)");
				lblAyudaTel.setBounds(370, 115, 135, 24);
				pnlDatos.add(lblAyudaTel);
			}
			{
				lblAyudaEmail = new JLabel("(opcional)");
				lblAyudaEmail.setBounds(370, 145, 120, 24);
				pnlDatos.add(lblAyudaEmail);
			}
			{
				btnAgregar = new JButton("Agregar");
				btnAgregar.addActionListener(this);
				btnAgregar.setBounds(510, 67, 140, 28);
				pnlDatos.add(btnAgregar);
			}
			{
				btnModificar = new JButton("Modificar");
				btnModificar.addActionListener(this);
				btnModificar.setBounds(510, 105, 140, 28);
				pnlDatos.add(btnModificar);
			}
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(this);
				btnEliminar.setBounds(510, 143, 140, 28);
				pnlDatos.add(btnEliminar);
			}
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 205, 670, 210);
			contentPanel.add(scrollPane);
			{
				tblCliente = new JTable();
				tblCliente.setModel(new DefaultTableModel(
					new Object[][] {
					},
					new String[] {
						"ID", "DNI", "Nombres", "Apellidos", "Tel\u00E9fono", "Email", "Puntos"
					}
				));
				scrollPane.setViewportView(tblCliente);
			}
		}
		Estilo.tabla(tblCliente, 40, 80, 110, 120, 90, 150, 60);
		Estilo.centrar(tblCliente, 0, 1, 4, 6);
		Estilo.pista(lblAyudaDni);
		Estilo.pista(lblAyudaTel);
		Estilo.pista(lblAyudaEmail);
		Estilo.limitar(txtDNI, 8);
		Estilo.limitar(txtNombres, 60);
		Estilo.limitar(txtApellidos, 80);
		Estilo.limitar(txtTelefono, 9);
		Estilo.limitar(txtEmail, 100);
		Estilo.cerrarConEsc(this);
		getRootPane().setDefaultButton(btnAgregar);
		{
			btnBuscar = new JButton("Buscar");
			btnBuscar.addActionListener(this);
			btnBuscar.setBounds(510, 27, 140, 28);
			pnlDatos.add(btnBuscar);
		}
		tblCliente.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent ev) {
				if (!ev.getValueIsAdjusting())
					Mostrar_Datos();
			}
		});
		Listar_Clientes();
		pack();
		setResizable(false);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBuscar) {
			do_btnBuscar_actionPerformed(e);
		}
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
	/** Lee y valida los campos. Devuelve el cliente listo, o null si algo está mal (ya avisó). */
	private Cliente Leer_Validar() {
		String dni = txtDNI.getText().trim();
		String nom = txtNombres.getText().trim();
		String ape = txtApellidos.getText().trim();
		String tel = txtTelefono.getText().trim();
		String mail = txtEmail.getText().trim();
		if (!dni.matches("\\d{8}")) {
			Mostrar_Aviso("El DNI debe tener 8 dígitos.");
			txtDNI.requestFocus();
			return null;
		}
		if (nom.isEmpty()) {
			Mostrar_Aviso("Ingrese los nombres.");
			txtNombres.requestFocus();
			return null;
		}
		if (nom.matches(".*\\d.*")) {
			Mostrar_Aviso("No es posible ingresar números en los nombres.");
			txtNombres.requestFocus();
			return null;
		}
		if (!Estilo.nombreValido(nom)) {
			Mostrar_Aviso("Los nombres solo pueden tener letras.");
			txtNombres.requestFocus();
			return null;
		}
		if (ape.isEmpty()) {
			Mostrar_Aviso("Ingrese los apellidos.");
			txtApellidos.requestFocus();
			return null;
		}
		if (ape.matches(".*\\d.*")) {
			Mostrar_Aviso("No es posible ingresar números en los apellidos.");
			txtApellidos.requestFocus();
			return null;
		}
		if (!Estilo.nombreValido(ape)) {
			Mostrar_Aviso("Los apellidos solo pueden tener letras.");
			txtApellidos.requestFocus();
			return null;
		}
		if (!tel.isEmpty() && !tel.matches("9\\d{8}")) {
			Mostrar_Aviso("El teléfono debe tener 9 dígitos y empezar con el número 9.");
			txtTelefono.requestFocus();
			return null;
		}
		if (!mail.isEmpty() && !mail.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			Mostrar_Aviso("El email no es válido.");
			txtEmail.requestFocus();
			return null;
		}
		return new Cliente(dni, nom, ape, tel, mail);
	}

	/** Busca otro cliente con el mismo DNI o los mismos nombres y apellidos. */
	private Cliente Buscar_Repetido(Cliente c, Cliente ignorar) {
		Cliente dup = Datos.clientes.BuscarDni(c.getDni());
		if (dup != null && dup != ignorar)
			return dup;
		dup = Datos.clientes.BuscarNombreCompleto(c.getNombres(), c.getApellidos());
		if (dup != null && dup != ignorar)
			return dup;
		return null;
	}

	/** Busca un cliente por el DNI escrito y lo selecciona en la tabla (carga sus datos en el formulario). */
	protected void do_btnBuscar_actionPerformed(ActionEvent e) {
		String dni = txtDNI.getText().trim();
		if (!dni.matches("\\d{8}")) {
			Mostrar_Aviso("Escriba en el campo DNI los 8 dígitos del cliente a buscar.");
			txtDNI.requestFocus();
			return;
		}
		Cliente c = Datos.clientes.BuscarDni(dni);
		if (c == null) {
			Mostrar_Aviso("No se encontró ningún cliente con el DNI " + dni + ".");
			txtDNI.requestFocus();
			return;
		}
		for (int i = 0; i < tblCliente.getRowCount(); i++) {
			if ((Integer) tblCliente.getValueAt(i, 0) == c.getIdCliente()) {
				tblCliente.setRowSelectionInterval(i, i);
				tblCliente.scrollRectToVisible(tblCliente.getCellRect(i, 0, true));
				break;
			}
		}
	}

	protected void do_btnAgregar_actionPerformed(ActionEvent e) {
		Cliente nuevo = Leer_Validar();
		if (nuevo == null)
			return;
		if (Buscar_Repetido(nuevo, null) != null) {
			Mostrar_Aviso("Este cliente ya existe.");
			txtDNI.requestFocus();
			return;
		}
		try {
			Datos.clientes.Adicionar(nuevo);
			Mostrar_Info("Cliente registrado.");
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Clientes();
		Limpiar();
	}

	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		Cliente sel = Cliente_Seleccionado();
		if (sel == null) {
			Mostrar_Aviso("Seleccione un cliente de la tabla para modificarlo.");
			return;
		}
		Cliente nuevo = Leer_Validar();
		if (nuevo == null)
			return;
		if (Buscar_Repetido(nuevo, sel) != null) {
			Mostrar_Aviso("Este cliente ya existe.");
			txtDNI.requestFocus();
			return;
		}
		if (sel.getDni().equals(nuevo.getDni()) && sel.getNombres().equals(nuevo.getNombres())
				&& sel.getApellidos().equals(nuevo.getApellidos()) && sel.getTelefono().equals(nuevo.getTelefono())
				&& sel.getEmail().equals(nuevo.getEmail())) {
			Mostrar_Aviso("No hay cambios que guardar.");
			return;
		}
		try {
			Datos.clientes.Actualizar(sel, nuevo.getDni(), nuevo.getNombres(), nuevo.getApellidos(),
					nuevo.getTelefono(), nuevo.getEmail());
			Mostrar_Info("Cliente actualizado.");
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Clientes();
		Limpiar();
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		Cliente c = Cliente_Seleccionado();
		if (c == null) {
			Mostrar_Aviso("Seleccione un cliente de la tabla.");
			return;
		}
		if (Datos.compras.TieneCompras(c) || Datos.canjes.TieneCanjes(c)) {
			Mostrar_Aviso("No se puede eliminar: el cliente tiene compras o canjes registrados.");
			return;
		}
		if (Confirmar("¿Eliminar a " + c.NombreCompleto() + "?")) {
			try {
				Datos.clientes.Eliminar(c);
			} catch (DatosException ex) {
				Mostrar_Error(ex.getMessage());
				return;
			}
			Listar_Clientes();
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
		DefaultTableModel m = (DefaultTableModel) tblCliente.getModel();
		m.addRow(fila);
	}
	private void Listar_Clientes() {
		DefaultTableModel m = (DefaultTableModel) tblCliente.getModel();
		m.setRowCount(0);
		for (int i = 0; i < Datos.clientes.Tamaño(); i++) {
			Cliente c = Datos.clientes.Obtener(i);
			Imprimir(new Object[] { c.getIdCliente(), c.getDni(), c.getNombres(), c.getApellidos(), c.getTelefono(),
					c.getEmail(), c.getPuntos() });
		}
	}
	private Cliente Cliente_Seleccionado() {
		int fila = tblCliente.getSelectedRow();
		if (fila < 0)
			return null;
		return Datos.clientes.Buscar((Integer) tblCliente.getValueAt(fila, 0));
	}
	private void Mostrar_Datos() {
		Cliente c = Cliente_Seleccionado();
		if (c == null)
			return;
		txtDNI.setText(c.getDni());
		txtNombres.setText(c.getNombres());
		txtApellidos.setText(c.getApellidos());
		txtTelefono.setText(c.getTelefono());
		txtEmail.setText(c.getEmail());
	}
	private void Limpiar() {
		txtDNI.setText("");
		txtNombres.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEmail.setText("");
		tblCliente.clearSelection();
		txtDNI.requestFocus();
	}
}
