package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import dao.Conexion;
import dao.DatosException;
import dao.UsuarioDAO;
import modelo.Datos;

/**
 * Pantalla de inicio de sesión. TODO EL PROGRAMA ARRANCA AQUÍ (Run As > Java Application).
 * Flujo: Login correcto -> Presentación (GuiPresentacion) -> Ventana principal (VPrincipal).
 */
public class GuiLogin extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtUsuario;
	private JPasswordField txtClave;
	private JButton btnIngresar;
	private JButton btnSalir;
	private boolean autenticado = false;
	private final UsuarioDAO dao = new UsuarioDAO();

	public static void main(String[] args) {
		Estilo.iniciar();
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					// 1) comprobar MySQL  2) cargar los datos
					Conexion.probar();
					Datos.cargar();
				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, Conexion.explicar(e), "No se pudo conectar con MySQL",
							JOptionPane.ERROR_MESSAGE);
					System.exit(1);
					return;
				}
				// 3) login
				GuiLogin login = new GuiLogin();
				login.setLocationRelativeTo(null);
				login.setVisible(true); // modal: espera hasta que se cierre
				if (!login.isAutenticado()) {
					System.exit(0);
					return;
				}
				// 4) presentación (modal) y 5) ventana principal
				GuiPresentacion presentacion = new GuiPresentacion();
				presentacion.setLocationRelativeTo(null);
				presentacion.setVisible(true);

				VPrincipal frame = new VPrincipal();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);
			}
		});
	}

	public GuiLogin() {
		setTitle("Iniciar sesión");
		setModal(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setPreferredSize(new Dimension(360, 240));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblTitulo = new JLabel("Acceso al sistema", SwingConstants.CENTER);
		lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 20f));
		lblTitulo.setBounds(10, 15, 340, 30);
		contentPanel.add(lblTitulo);

		JLabel lblSub = new JLabel("Programa de puntos y recompensas", SwingConstants.CENTER);
		Estilo.pista(lblSub);
		lblSub.setBounds(10, 47, 340, 20);
		contentPanel.add(lblSub);

		JLabel lblUsuario = new JLabel("Usuario:");
		lblUsuario.setBounds(30, 85, 80, 24);
		contentPanel.add(lblUsuario);

		txtUsuario = new JTextField();
		txtUsuario.setBounds(115, 85, 210, 24);
		contentPanel.add(txtUsuario);
		Estilo.limitar(txtUsuario, 30);

		JLabel lblClave = new JLabel("Contraseña:");
		lblClave.setBounds(30, 120, 80, 24);
		contentPanel.add(lblClave);

		txtClave = new JPasswordField();
		txtClave.setBounds(115, 120, 210, 24);
		contentPanel.add(txtClave);

		btnIngresar = new JButton("Ingresar");
		btnIngresar.addActionListener(this);
		btnIngresar.setBounds(60, 175, 110, 30);
		contentPanel.add(btnIngresar);

		btnSalir = new JButton("Salir");
		btnSalir.addActionListener(this);
		btnSalir.setBounds(190, 175, 110, 30);
		contentPanel.add(btnSalir);

		Estilo.cerrarConEsc(this);
		getRootPane().setDefaultButton(btnIngresar);
		pack();
		setResizable(false);
	}

	public boolean isAutenticado() {
		return autenticado;
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnSalir) {
			dispose();
		}
		if (e.getSource() == btnIngresar) {
			do_btnIngresar_actionPerformed(e);
		}
	}

	protected void do_btnIngresar_actionPerformed(ActionEvent e) {
		String usuario = txtUsuario.getText().trim();
		String clave = new String(txtClave.getPassword());
		if (usuario.isEmpty() || clave.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Ingrese su usuario y contraseña.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			(usuario.isEmpty() ? txtUsuario : txtClave).requestFocus();
			return;
		}
		try {
			if (dao.validar(usuario, clave) == null) {
				JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Acceso denegado",
						JOptionPane.ERROR_MESSAGE);
				txtClave.setText("");
				txtClave.requestFocus();
				return;
			}
		} catch (DatosException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE);
			return;
		}
		autenticado = true;
		dispose();
	}
}
