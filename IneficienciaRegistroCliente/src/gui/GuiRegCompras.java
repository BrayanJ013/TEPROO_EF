package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import dao.DatosException;
import modelo.Cliente;
import modelo.Compra;
import modelo.Datos;
import modelo.DetalleCompra;
import modelo.Producto;

public class GuiRegCompras extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JPanel pnlCompra;
	private JComboBox<Cliente> cboClienterc;
	private JComboBox<Producto> cboProductorc;
	private JLabel lblCantidadc;
	private JLabel lblStockDisp;
	private JSpinner spinner;
	private JButton btnAgregar;
	private JScrollPane scrollPane;
	private JTable tblDetalleCompra;
	private JButton btnQuitarselec;
	private JButton btnRegistrarcompra;
	private JLabel lblTotal;
	private JLabel lblPuntosGanar;
	private final List<DetalleCompra> detalles = new ArrayList<DetalleCompra>();

	/**
	 * Create the dialog.
	 */
	public GuiRegCompras() {
		setTitle("Registro de Compras");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(560, 425));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			pnlCompra = new JPanel();
			pnlCompra.setBorder(BorderFactory.createTitledBorder("Nueva compra"));
			pnlCompra.setBounds(10, 10, 540, 125);
			contentPanel.add(pnlCompra);
			pnlCompra.setLayout(null);
			{
				JLabel lblClienterc = new JLabel("Cliente:");
				lblClienterc.setBounds(15, 25, 70, 24);
				pnlCompra.add(lblClienterc);
			}
			{
				JLabel lblProductoc = new JLabel("Producto:");
				lblProductoc.setBounds(15, 58, 70, 24);
				pnlCompra.add(lblProductoc);
			}
			{
				cboClienterc = new JComboBox<Cliente>();
				cboClienterc.setBounds(90, 25, 300, 24);
				pnlCompra.add(cboClienterc);
			}
			{
				cboProductorc = new JComboBox<Producto>();
				cboProductorc.setBounds(90, 58, 215, 24);
				pnlCompra.add(cboProductorc);
			}
			{
				lblCantidadc = new JLabel("Cantidad:");
				lblCantidadc.setBounds(315, 58, 60, 24);
				pnlCompra.add(lblCantidadc);
			}
			{
				spinner = new JSpinner();
				spinner.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
				spinner.setBounds(378, 58, 50, 24);
				pnlCompra.add(spinner);
			}
			{
				btnAgregar = new JButton("Agregar");
				btnAgregar.addActionListener(this);
				btnAgregar.setBounds(438, 57, 90, 26);
				pnlCompra.add(btnAgregar);
			}
			{
				lblStockDisp = new JLabel("Stock disponible: -");
				lblStockDisp.setBounds(90, 90, 300, 22);
				pnlCompra.add(lblStockDisp);
			}
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 145, 540, 190);
			contentPanel.add(scrollPane);
			{
				tblDetalleCompra = new JTable();
				tblDetalleCompra.setModel(new DefaultTableModel(
					new Object[][] {
					},
					new String[] {
						"Producto", "Cantidad", "Precio (S/)", "Subtotal (S/)"
					}
				));
				scrollPane.setViewportView(tblDetalleCompra);
			}
		}
		{
			lblTotal = new JLabel("Total: S/ 0.00");
			lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 15f));
			lblTotal.setBounds(10, 345, 260, 24);
			contentPanel.add(lblTotal);
		}
		{
			lblPuntosGanar = new JLabel("Puntos a ganar: 0");
			lblPuntosGanar.setHorizontalAlignment(SwingConstants.RIGHT);
			lblPuntosGanar.setBounds(290, 345, 250, 24);
			contentPanel.add(lblPuntosGanar);
		}
		{
			btnQuitarselec = new JButton("Quitar seleccionado");
			btnQuitarselec.addActionListener(this);
			btnQuitarselec.setBounds(10, 380, 170, 28);
			contentPanel.add(btnQuitarselec);
		}
		{
			btnRegistrarcompra = new JButton("Registrar compra");
			btnRegistrarcompra.addActionListener(this);
			btnRegistrarcompra.setBounds(380, 380, 170, 28);
			contentPanel.add(btnRegistrarcompra);
		}
		Estilo.tabla(tblDetalleCompra, 230, 70, 100, 110);
		Estilo.centrar(tblDetalleCompra, 1);
		Estilo.derecha(tblDetalleCompra, 2, 3);
		Estilo.cerrarConEsc(this);
		getRootPane().setDefaultButton(btnAgregar);

		// Corrección: antes los combos nunca se llenaban y no se podía registrar ninguna compra
		for (int i = 0; i < Datos.clientes.Tamaño(); i++)
			cboClienterc.addItem(Datos.clientes.Obtener(i));
		for (int i = 0; i < Datos.productos.Tamaño(); i++)
			cboProductorc.addItem(Datos.productos.Obtener(i));
		cboProductorc.addActionListener(this);
		Mostrar_Stock();
		pack();
		setResizable(false);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboProductorc) {
			Mostrar_Stock();
		}
		if (e.getSource() == btnRegistrarcompra) {
			do_btnRegistrarcompra_actionPerformed(e);
		}
		if (e.getSource() == btnQuitarselec) {
			do_btnQuitarselec_actionPerformed(e);
		}
		if (e.getSource() == btnAgregar) {
			do_btnAgregar_actionPerformed(e);
		}
	}
	protected void do_btnAgregar_actionPerformed(ActionEvent e) {
		Producto p = (Producto) cboProductorc.getSelectedItem();
		if (p == null) {
			Mostrar_Aviso("Seleccione un producto.");
			return;
		}
		int cant = (Integer) spinner.getValue();
		DetalleCompra existente = null;
		for (DetalleCompra d : detalles)
			if (d.getProducto() == p)
				existente = d;
		int yaEnLista = existente == null ? 0 : existente.getCantidad();
		if (yaEnLista + cant > p.getStock()) {
			Mostrar_Aviso("Stock insuficiente de " + p.getNombre() + ". Disponible: " + p.getStock() + ", en la compra: "
					+ yaEnLista + ".");
			return;
		}
		if (existente == null)
			detalles.add(new DetalleCompra(p, cant));
		else
			existente.setCantidad(yaEnLista + cant);
		spinner.setValue(1);
		Actualizar_Detalle();
	}
	protected void do_btnQuitarselec_actionPerformed(ActionEvent e) {
		int fila = tblDetalleCompra.getSelectedRow();
		if (fila < 0) {
			Mostrar_Aviso("Seleccione un ítem de la tabla.");
			return;
		}
		detalles.remove(fila);
		Actualizar_Detalle();
	}
	protected void do_btnRegistrarcompra_actionPerformed(ActionEvent e) {
		Cliente c = (Cliente) cboClienterc.getSelectedItem();
		if (c == null) {
			Mostrar_Aviso("Seleccione un cliente.");
			return;
		}
		if (detalles.isEmpty()) {
			Mostrar_Aviso("Agregue al menos un producto.");
			return;
		}
		Compra compra = new Compra(c);
		for (DetalleCompra d : detalles)
			compra.agregarDetalle(d);
		try {
			// guarda en MySQL y actualiza stock y puntos (todo o nada)
			Datos.compras.Adicionar(compra);
		} catch (DatosException ex) {
			Mostrar_Error(ex.getMessage());
			return;
		}
		detalles.clear();
		Actualizar_Detalle();
		Mostrar_Stock();
		Mostrar_Info("Compra N° " + compra.getIdCompra() + " registrada.\nTotal: S/ " + Estilo.dinero(compra.getTotal())
				+ "\nPuntos ganados: " + compra.getPuntosGanados() + " (acumulado: " + c.getPuntos() + ")");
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
	boolean Confirma(String t) {
		return JOptionPane.showConfirmDialog(this, t, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}
	void Imprimir (Object[] fila) {
		DefaultTableModel m = (DefaultTableModel) tblDetalleCompra.getModel();
		m.addRow(fila);
	}
	void Mostrar_Stock() {
		Producto p = (Producto) cboProductorc.getSelectedItem();
		lblStockDisp.setText(p == null ? "Stock disponible: -" : "Stock disponible: " + p.getStock());
	}
	void Actualizar_Detalle() {
		DefaultTableModel m = (DefaultTableModel) tblDetalleCompra.getModel();
		m.setRowCount(0);
		double total = 0;
		for (DetalleCompra d : detalles) {
			Imprimir(new Object[] { d.getProducto().getNombre(), d.getCantidad(),
					Estilo.dinero(d.getPrecioUnitario()), Estilo.dinero(d.getSubtotal()) });
			total += d.getSubtotal();
		}
		lblTotal.setText("Total: S/ " + Estilo.dinero(total));
		lblPuntosGanar.setText("Puntos a ganar: " + Compra.CalcularPuntos(total));
	}
}
