package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
import modelo.Canje;
import modelo.Cliente;
import modelo.Datos;
import modelo.Recompensa;

public class GuiRecompensa extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JPanel pnlDatos;
	private JPanel pnlCanje;
	private JLabel lblNombrer;
	private JLabel lblPuntosr;
	private JTextField txtNom;
	private JLabel lblStock;
	private JTextField txtPuntos;
	private JTextField txtStock;
	private JScrollPane scrollPane;
	private JTable tblRecompensa;
	private JButton btnNuevo;
	private JButton btnGuardar;
	private JLabel lblCli;
	private JLabel lblPuntosCli;
	private JComboBox<Cliente> cboCliente;
	private JButton btnCanjear;
	private JButton btnEliminar;

	/**
	 * Create the dialog.
	 */
	public GuiRecompensa() {
		setTitle("Recompensas");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(560, 445));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			pnlDatos = new JPanel();
			pnlDatos.setBorder(BorderFactory.createTitledBorder("Datos de la recompensa"));
			pnlDatos.setBounds(10, 10, 540, 130);
			contentPanel.add(pnlDatos);
			pnlDatos.setLayout(null);
			{
				lblNombrer = new JLabel("Nombre:");
				lblNombrer.setBounds(15, 25, 120, 24);
				pnlDatos.add(lblNombrer);
			}
			{
				lblPuntosr = new JLabel("Puntos requeridos:");
				lblPuntosr.setBounds(15, 55, 120, 24);
				pnlDatos.add(lblPuntosr);
			}
			{
				lblStock = new JLabel("Stock:");
				lblStock.setBounds(15, 85, 120, 24);
				pnlDatos.add(lblStock);
			}
			{
				txtNom = new JTextField();
				txtNom.setBounds(140, 25, 210, 24);
				pnlDatos.add(txtNom);
				txtNom.setColumns(10);
			}
			{
				txtPuntos = new JTextField();
				txtPuntos.setBounds(140, 55, 210, 24);
				pnlDatos.add(txtPuntos);
				txtPuntos.setColumns(10);
			}
			{
				txtStock = new JTextField();
				txtStock.setBounds(140, 85, 210, 24);
				pnlDatos.add(txtStock);
				txtStock.setColumns(10);
			}
			{
				btnNuevo = new JButton("Nuevo");
				btnNuevo.addActionListener(this);
				btnNuevo.setBounds(385, 25, 130, 28);
				pnlDatos.add(btnNuevo);
			}
			{
				btnGuardar = new JButton("Guardar");
				btnGuardar.addActionListener(this);
				btnGuardar.setBounds(385, 55, 130, 28);
				pnlDatos.add(btnGuardar);
			}
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(this);
				btnEliminar.setBounds(385, 85, 130, 28);
				pnlDatos.add(btnEliminar);
			}
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 150, 540, 165);
			contentPanel.add(scrollPane);
			{
				tblRecompensa = new JTable();
				tblRecompensa.setModel(new DefaultTableModel(
					new Object[][] {
					},
					new String[] {
						"ID", "Recompensa", "Puntos", "Stock"
					}
				));
				scrollPane.setViewportView(tblRecompensa);
			}
		}
		{
			pnlCanje = new JPanel();
			pnlCanje.setBorder(BorderFactory.createTitledBorder("Canjear recompensa seleccionada"));
			pnlCanje.setBounds(10, 325, 540, 105);
			contentPanel.add(pnlCanje);
			pnlCanje.setLayout(null);
			{
				lblCli = new JLabel("Cliente:");
				lblCli.setBounds(15, 25, 60, 24);
				pnlCanje.add(lblCli);
			}
			{
				cboCliente = new JComboBox<Cliente>();
				cboCliente.setBounds(80, 25, 270, 24);
				pnlCanje.add(cboCliente);
			}
			{
				lblPuntosCli = new JLabel("Puntos disponibles: -");
				lblPuntosCli.setBounds(80, 62, 270, 24);
				pnlCanje.add(lblPuntosCli);
			}
			{
				btnCanjear = new JButton("Canjear");
				btnCanjear.addActionListener(this);
				btnCanjear.setBounds(385, 40, 130, 28);
				pnlCanje.add(btnCanjear);
			}
		}
		Estilo.tabla(tblRecompensa, 40, 260, 80, 80);
		Estilo.centrar(tblRecompensa, 0, 2, 3);
		Estilo.limitar(txtNom, 80);
		Estilo.cerrarConEsc(this);
		getRootPane().setDefaultButton(btnGuardar);
		tblRecompensa.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent ev) {
				if (!ev.getValueIsAdjusting())
					Mostrar_Datos();
			}
		});
		for (int i = 0; i < Datos.clientes.Tamaño(); i++)
			cboCliente.addItem(Datos.clientes.Obtener(i));
		cboCliente.addActionListener(this);
		Mostrar_Puntos_Cliente();
		Listar_Recompensas();
		pack();
		setResizable(false);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboCliente) {
			Mostrar_Puntos_Cliente();
		}
		if (e.getSource() == btnCanjear) {
			do_btnCanjear_actionPerformed(e);
		}
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
		if (e.getSource() == btnGuardar) {
			do_btnGuardar_actionPerformed(e);
		}
		if (e.getSource() == btnNuevo) {
			do_btnNuevo_actionPerformed(e);
		}
	}
	protected void do_btnNuevo_actionPerformed(ActionEvent e) {
		Limpiar();
	}
	protected void do_btnGuardar_actionPerformed(ActionEvent e) {
		String nom = txtNom.getText().trim();
		if (nom.isEmpty()) {
			Mostrar_Aviso("Ingrese el nombre de la recompensa.");
			txtNom.requestFocus();
			return;
		}
		int puntos, stock;
		try {
			puntos = Integer.parseInt(txtPuntos.getText().trim());
		} catch (NumberFormatException ex) {
			Mostrar_Aviso("Los puntos requeridos deben ser un número entero.");
			txtPuntos.requestFocus();
			return;
		}
		if (puntos <= 0) {
			Mostrar_Aviso("Los puntos requeridos deben ser mayores que 0.");
			txtPuntos.requestFocus();
			return;
		}
		try {
			stock = Integer.parseInt(txtStock.getText().trim());
		} catch (NumberFormatException ex) {
			Mostrar_Aviso("El stock debe ser un número entero.");
			txtStock.requestFocus();
			return;
		}
		if (stock < 0) {
			Mostrar_Aviso("El stock no puede ser negativo.");
			txtStock.requestFocus();
			return;
		}
		Recompensa sel = Recompensa_Seleccionada();
		Recompensa dup = Datos.recompensas.BuscarNombre(nom);
		if (dup != null && dup != sel) {
			Mostrar_Aviso("Ya existe una recompensa con ese nombre.");
			txtNom.requestFocus();
			return;
		}
		try {
			if (sel == null) {
				Datos.recompensas.Adicionar(new Recompensa(nom, puntos, stock));
				Mostrar_Info("Recompensa registrada.");
			} else {
				Datos.recompensas.Actualizar(sel, nom, puntos, stock);
				Mostrar_Info("Recompensa actualizada.");
			}
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Recompensas();
		Limpiar();
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		Recompensa r = Recompensa_Seleccionada();
		if (r == null) {
			Mostrar_Aviso("Seleccione una recompensa de la tabla.");
			return;
		}
		for (int i = 0; i < Datos.canjes.Tamaño(); i++)
			if (Datos.canjes.Obtener(i).getRecompensa() == r) {
				Mostrar_Aviso("No se puede eliminar: la recompensa ya fue canjeada.");
				return;
			}
		if (Confirmar("¿Eliminar la recompensa " + r.getNombre() + "?")) {
			try {
				Datos.recompensas.Eliminar(r);
			} catch (DatosException ex) {
				Mostrar_Error(ex.getMessage());
				return;
			}
			Listar_Recompensas();
			Limpiar();
		}
	}
	protected void do_btnCanjear_actionPerformed(ActionEvent e) {
		Recompensa r = Recompensa_Seleccionada();
		if (r == null) {
			Mostrar_Aviso("Seleccione la recompensa a canjear.");
			return;
		}
		Cliente c = (Cliente) cboCliente.getSelectedItem();
		if (c == null) {
			Mostrar_Aviso("Seleccione un cliente.");
			return;
		}
		if (r.getStock() <= 0) {
			Mostrar_Aviso("La recompensa no tiene stock.");
			return;
		}
		if (c.getPuntos() < r.getPuntosRequeridos()) {
			Mostrar_Aviso("Puntos insuficientes: " + c.NombreCompleto() + " tiene " + c.getPuntos() + " y se requieren "
					+ r.getPuntosRequeridos() + ".");
			return;
		}
		if (!Confirmar("¿Canjear \"" + r.getNombre() + "\" por " + r.getPuntosRequeridos() + " puntos a "
				+ c.NombreCompleto() + "?"))
			return;
		Canje canje;
		try {
			canje = Datos.canjes.Canjear(c, r);
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		Listar_Recompensas();
		Mostrar_Puntos_Cliente();
		Mostrar_Info("Canje N° " + canje.getIdCanje() + " realizado. Puntos restantes: " + c.getPuntos());
	}
	void Mostrar_Aviso(String t) {
		JOptionPane.showMessageDialog(this, t, "Aviso", JOptionPane.WARNING_MESSAGE);
	}
	void Mostrar_Info(String t) {
		JOptionPane.showMessageDialog(this, t, "Información", JOptionPane.INFORMATION_MESSAGE);
	}
	void Mostrar_Error(String t) {
		JOptionPane.showMessageDialog(this, t, "Error de base de datos", JOptionPane.ERROR_MESSAGE);
	}
	boolean Confirmar(String t) {
		return JOptionPane.showConfirmDialog(this, t, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	void Imprimir(Object[] fila) {
		DefaultTableModel m = (DefaultTableModel) tblRecompensa.getModel();
		m.addRow(fila);
	}
	void Listar_Recompensas() {
		DefaultTableModel m = (DefaultTableModel) tblRecompensa.getModel();
		m.setRowCount(0);
		for (int i = 0; i < Datos.recompensas.Tamaño(); i++) {
			Recompensa r = Datos.recompensas.Obtener(i);
			Imprimir(new Object[] { r.getIdRecompensa(), r.getNombre(), r.getPuntosRequeridos(), r.getStock() });
		}
	}
	private Recompensa Recompensa_Seleccionada() {
		int fila = tblRecompensa.getSelectedRow();
		if (fila < 0)
			return null;
		return Datos.recompensas.Buscar((Integer) tblRecompensa.getValueAt(fila, 0));
	}
	void Mostrar_Puntos_Cliente() {
		Cliente c = (Cliente) cboCliente.getSelectedItem();
		lblPuntosCli.setText(c == null ? "Puntos disponibles: -" : "Puntos disponibles: " + c.getPuntos());
	}
	void Mostrar_Datos() {
		Recompensa r = Recompensa_Seleccionada();
		if (r == null)
			return;
		txtNom.setText(r.getNombre());
		txtPuntos.setText(String.valueOf(r.getPuntosRequeridos()));
		txtStock.setText(String.valueOf(r.getStock()));
	}
	void Limpiar() {
		txtNom.setText("");
		txtPuntos.setText("");
		txtStock.setText("");
		tblRecompensa.clearSelection();
		txtNom.requestFocus();
	}
}
