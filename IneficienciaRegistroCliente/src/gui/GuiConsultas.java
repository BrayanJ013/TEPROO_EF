package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import modelo.Canje;
import modelo.Cliente;
import modelo.Compra;
import modelo.Datos;
import modelo.DetalleCompra;

public class GuiConsultas extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTable tblCompras;
	private JTable tblCanjes;
	private JComboBox<Cliente> cboCliente;
	private JLabel lblPuntoDis;
	private JLabel lblTotalComprado;

	/**
	 * Create the dialog.
	 */
	public GuiConsultas() {
		setTitle("Consultas");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(610, 400));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblCliente = new JLabel("Cliente:");
			lblCliente.setBounds(10, 12, 60, 24);
			contentPanel.add(lblCliente);
		}
		{
			cboCliente = new JComboBox<Cliente>();
			cboCliente.setBounds(75, 12, 515, 24);
			contentPanel.add(cboCliente);
		}
		{
			lblPuntoDis = new JLabel("Puntos disponibles: -");
			lblPuntoDis.setFont(lblPuntoDis.getFont().deriveFont(Font.BOLD));
			lblPuntoDis.setBounds(10, 45, 280, 22);
			contentPanel.add(lblPuntoDis);
		}
		{
			lblTotalComprado = new JLabel("Total comprado: S/ -");
			lblTotalComprado.setHorizontalAlignment(SwingConstants.RIGHT);
			lblTotalComprado.setBounds(300, 45, 290, 22);
			contentPanel.add(lblTotalComprado);
		}
		{
			JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
			tabbedPane.setBounds(10, 75, 590, 315);
			contentPanel.add(tabbedPane);
			{
				JScrollPane scrollPane = new JScrollPane();
				tabbedPane.addTab("Compras", null, scrollPane, null);
				{
					tblCompras = new JTable();
					tblCompras.setModel(new DefaultTableModel(
						new Object[][] {
						},
						new String[] {
							"N\u00B0 compra", "Fecha", "Detalle", "Total (S/)", "Puntos"
						}
					));
					scrollPane.setViewportView(tblCompras);
				}
			}
			{
				JScrollPane scrollPane = new JScrollPane();
				tabbedPane.addTab("Canjes", null, scrollPane, null);
				{
					tblCanjes = new JTable();
					tblCanjes.setModel(new DefaultTableModel(
						new Object[][] {
						},
						new String[] {
							"N\u00B0 canje", "Fecha", "Recompensa", "Puntos usados"
						}
					));
					scrollPane.setViewportView(tblCanjes);
				}
			}
		}
		Estilo.tabla(tblCompras, 70, 115, 250, 75, 60);
		Estilo.centrar(tblCompras, 0, 1, 4);
		Estilo.derecha(tblCompras, 3);
		Estilo.tabla(tblCanjes, 70, 120, 250, 100);
		Estilo.centrar(tblCanjes, 0, 1, 3);
		Estilo.cerrarConEsc(this);
		for (int i = 0; i < Datos.clientes.Tamaño(); i++)
			cboCliente.addItem(Datos.clientes.Obtener(i));
		// al elegir otro cliente la consulta se actualiza sola
		cboCliente.addActionListener(this);
		if (cboCliente.getItemCount() > 0)
			Consultar();
		pack();
		setResizable(false);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboCliente) {
			Consultar();
		}
	}
	private void Consultar() {
		Cliente c = (Cliente) cboCliente.getSelectedItem();
		if (c == null)
			return;
		DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		double totalComprado = 0;
		DefaultTableModel mc = (DefaultTableModel) tblCompras.getModel();
		mc.setRowCount(0);
		for (int i = 0; i < Datos.compras.Tamaño(); i++) {
			Compra x = Datos.compras.Obtener(i);
			if (x.getCliente() == c) {
				mc.addRow(new Object[] { x.getIdCompra(), x.getFecha().format(f), Resumen_Detalle(x),
						Estilo.dinero(x.getTotal()), x.getPuntosGanados() });
				totalComprado += x.getTotal();
			}
		}
		DefaultTableModel mk = (DefaultTableModel) tblCanjes.getModel();
		mk.setRowCount(0);
		for (int i = 0; i < Datos.canjes.Tamaño(); i++) {
			Canje x = Datos.canjes.Obtener(i);
			if (x.getCliente() == c)
				mk.addRow(new Object[] { x.getIdCanje(), x.getFecha().format(f), x.getRecompensa().getNombre(),
						x.getPuntosUsados() });
		}
		lblPuntoDis.setText("Puntos disponibles: " + c.getPuntos());
		lblTotalComprado.setText("Total comprado: S/ " + Estilo.dinero(totalComprado));
	}
	/** Texto tipo "2 x Latte, 1 x Espresso" con los productos de la compra. */
	private String Resumen_Detalle(Compra x) {
		StringBuilder sb = new StringBuilder();
		for (DetalleCompra d : x.getDetalles()) {
			if (sb.length() > 0)
				sb.append(", ");
			sb.append(d.getCantidad()).append(" x ").append(d.getProducto().getNombre());
		}
		return sb.toString();
	}
}
