package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import modelo.Compra;
import modelo.Datos;

public class VPrincipal extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnMantenimiento;
	private JMenu mnOperaciones;
	private JMenuItem mntmProductos;
	private JMenuItem mntmCliente;
	private JMenuItem mntmRecompensas;
	private JMenuItem mntmConsultas;
	private JMenuItem mntmRegistrarCompras;
	private JLabel lblClientes;
	private JLabel lblProductos;
	private JLabel lblCompras;
	private JLabel lblVentas;
	private JMenu mnProgramador;
	private JMenuItem mntmProgramadores;
	private JMenuItem mntmSalir;

	// El programa arranca desde GuiLogin.main (login -> presentación -> esta ventana).

	/**
	 * Create the frame.
	 */
	public VPrincipal() {
		setTitle("Registro de Compras");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		{
			menuBar = new JMenuBar();
			setJMenuBar(menuBar);
			{
				mnMantenimiento = new JMenu("Mantenimiento");
				menuBar.add(mnMantenimiento);
				{
					mntmCliente = new JMenuItem("Cliente");
					mntmCliente.addActionListener(this);
					mnMantenimiento.add(mntmCliente);
				}
				{
					mntmProductos = new JMenuItem("Productos");
					mntmProductos.addActionListener(this);
					mnMantenimiento.add(mntmProductos);
				}
				{
					mntmRecompensas = new JMenuItem("Recompensas");
					mntmRecompensas.addActionListener(this);
					mnMantenimiento.add(mntmRecompensas);
				}
				{
					mntmSalir = new JMenuItem("Salir");
					mntmSalir.addActionListener(this);
					mnMantenimiento.add(mntmSalir);
				}
			}
			{
				mnOperaciones = new JMenu("Operaciones");
				menuBar.add(mnOperaciones);
				{
					mntmRegistrarCompras = new JMenuItem("Registrar compras");
					mntmRegistrarCompras.addActionListener(this);
					mnOperaciones.add(mntmRegistrarCompras);
				}
				{
					mntmConsultas = new JMenuItem("Consultas");
					mntmConsultas.addActionListener(this);
					mnOperaciones.add(mntmConsultas);
				}
			}
			{
				mnProgramador = new JMenu("Programador");
				menuBar.add(mnProgramador);
				{
					mntmProgramadores = new JMenuItem("Programadores");
					mntmProgramadores.addActionListener(this);
					mnProgramador.add(mntmProgramadores);
				}
			}
		}
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setPreferredSize(new Dimension(640, 290));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			JLabel lblTitulo = new JLabel("Programa de puntos y recompensas");
			lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 22f));
			lblTitulo.setBounds(25, 20, 590, 34);
			contentPane.add(lblTitulo);
		}
		{
			JLabel lblSubtitulo = new JLabel("Registro de clientes, compras y canje de recompensas");
			Estilo.pista(lblSubtitulo);
			lblSubtitulo.setBounds(25, 56, 590, 20);
			contentPane.add(lblSubtitulo);
		}
		lblClientes = Crear_Tarjeta("Clientes", 25);
		lblProductos = Crear_Tarjeta("Productos", 175);
		lblCompras = Crear_Tarjeta("Compras", 325);
		lblVentas = Crear_Tarjeta("Ventas totales", 475);
		{
			JLabel lblAyuda = new JLabel("Use el menú Mantenimiento u Operaciones para comenzar.");
			lblAyuda.setBounds(25, 215, 590, 22);
			contentPane.add(lblAyuda);
		}
		{
			JLabel lblRegla = new JLabel("Regla de puntos: 1 punto por cada S/ " + Compra.SOLES_POR_PUNTO + " de compra.");
			Estilo.pista(lblRegla);
			lblRegla.setBounds(25, 240, 590, 22);
			contentPane.add(lblRegla);
		}
		Actualizar_Resumen();
		pack();
		setResizable(false);
	}
	/** Crea una tarjeta del resumen y devuelve la etiqueta donde va el número. */
	private JLabel Crear_Tarjeta(String titulo, int x) {
		JPanel tarjeta = new JPanel();
		tarjeta.setLayout(null);
		tarjeta.setBackground(Color.WHITE);
		tarjeta.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
		tarjeta.setBounds(x, 100, 140, 90);
		contentPane.add(tarjeta);

		JLabel valor = new JLabel("0", SwingConstants.CENTER);
		valor.setFont(valor.getFont().deriveFont(Font.BOLD, 20f));
		valor.setBounds(5, 15, 130, 36);
		tarjeta.add(valor);

		JLabel caption = new JLabel(titulo, SwingConstants.CENTER);
		Estilo.pista(caption);
		caption.setBounds(5, 55, 130, 22);
		tarjeta.add(caption);
		return valor;
	}
	/** Refresca los números de las tarjetas (se llama al volver de cada ventana). */
	private void Actualizar_Resumen() {
		lblClientes.setText(String.valueOf(Datos.clientes.Tamaño()));
		lblProductos.setText(String.valueOf(Datos.productos.Tamaño()));
		lblCompras.setText(String.valueOf(Datos.compras.Tamaño()));
		lblVentas.setText("S/ " + Estilo.dinero(Datos.compras.ImporteTotal()));
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmSalir) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
		if (e.getSource() == mntmProgramadores) {
			do_mntmProgramadores_actionPerformed(e);
		}
		if (e.getSource() == mntmConsultas) {
			do_mntmConsultas_actionPerformed(e);
		}
		if (e.getSource() == mntmRegistrarCompras) {
			do_mntmRegistrarCompras_actionPerformed(e);
		}
		if (e.getSource() == mntmRecompensas) {
			do_mntmRecompensas_actionPerformed(e);
		}
		if (e.getSource() == mntmProductos) {
			do_mntmProductos_actionPerformed(e);
		}
		if (e.getSource() == mntmCliente) {
			do_mntmCliente_actionPerformed(e);
		}
	}
	protected void do_mntmCliente_actionPerformed(ActionEvent e) {
		GuiCliente c= new GuiCliente();
		c.setModal(true);
		c.setLocationRelativeTo(this);
		c.setVisible(true);
		Actualizar_Resumen();
	}
	protected void do_mntmProductos_actionPerformed(ActionEvent e) {
		GuiProducto p= new GuiProducto();
		p.setModal(true);
		p.setLocationRelativeTo(this);
		p.setVisible(true);
		Actualizar_Resumen();
	}
	protected void do_mntmRecompensas_actionPerformed(ActionEvent e) {
		GuiRecompensa r=new GuiRecompensa();
		r.setModal(true);
		r.setLocationRelativeTo(this);
		r.setVisible(true);
		Actualizar_Resumen();
	}
	protected void do_mntmRegistrarCompras_actionPerformed(ActionEvent e) {
		GuiRegCompras rc= new GuiRegCompras();
		rc.setModal(true);
		rc.setLocationRelativeTo(this);
		rc.setVisible(true);
		Actualizar_Resumen();
	}
	protected void do_mntmConsultas_actionPerformed(ActionEvent e) {
		GuiConsultas cs=new GuiConsultas();
		cs.setModal(true);
		cs.setLocationRelativeTo(this);
		cs.setVisible(true);
		Actualizar_Resumen();
	}
	protected void do_mntmProgramadores_actionPerformed(ActionEvent e) {
		GuiProgramador pr = new GuiProgramador();
		pr.setModal(true);
		pr.setLocationRelativeTo(this);
		pr.setVisible(true);
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		System.exit(0);
	}
}
