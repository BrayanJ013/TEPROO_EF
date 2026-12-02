package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Presentación que aparece después del login: muestra solo la imagen de La Panera
 * con el botón "Ingresar" dentro de ella. Se cierra con el botón (o ENTER / ESC)
 * o sola a los 10 segundos.
 *
 * PARA CAMBIARLA: reemplaza la foto src/presentacion/presentacion.jpg por la tuya
 * (mismo nombre; si usas PNG cambia FOTO a "/presentacion/presentacion.png").
 */
public class GuiPresentacion extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;

	// ================== PERSONALIZA AQUÍ ==================
	private static final String FOTO = "/presentacion/presentacion.jpg";
	private static final int SEGUNDOS = 10; // 0 = no se cierra sola
	// ======================================================

	private static final int ANCHO = 720;
	private static final int ALTO = 340; // proporción de la imagen 1440x680

	private JButton btnIngresar;
	private Timer temporizador;

	public GuiPresentacion() {
		setModal(true);
		setUndecorated(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

		final URL url = GuiPresentacion.class.getResource(FOTO);
		final Image img = (url != null) ? new ImageIcon(url).getImage() : null;

		// ---- imagen de fondo con el botón encima ----
		JPanel raiz = new JPanel(null) {
			private static final long serialVersionUID = 1L;

			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (img != null) {
					((java.awt.Graphics2D) g).setRenderingHint(RenderingHints.KEY_INTERPOLATION,
							RenderingHints.VALUE_INTERPOLATION_BICUBIC);
					g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
				} else {
					g.setColor(Color.WHITE);
					g.drawString("(Coloca tu foto en src" + FOTO + ")", 20, 30);
				}
			}
		};
		raiz.setBackground(new Color(60, 40, 30));
		raiz.setPreferredSize(new Dimension(ANCHO, ALTO));
		raiz.setBorder(BorderFactory.createLineBorder(new Color(90, 60, 40), 2));
		setContentPane(raiz);

		btnIngresar = new JButton("Ingresar");
		btnIngresar.setBackground(new Color(250, 244, 236));
		btnIngresar.setForeground(new Color(90, 60, 40));
		btnIngresar.setFocusPainted(false);
		btnIngresar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnIngresar.addActionListener(this);
		btnIngresar.setBounds(16, ALTO - 48, 130, 32);
		raiz.add(btnIngresar);
		getRootPane().setDefaultButton(btnIngresar);
		Estilo.cerrarConEsc(this);

		pack();
		setResizable(false);

		if (SEGUNDOS > 0) {
			temporizador = new Timer(SEGUNDOS * 1000, this);
			temporizador.setRepeats(false);
			temporizador.start();
		}
	}

	public void actionPerformed(ActionEvent e) {
		if (temporizador != null)
			temporizador.stop();
		dispose();
	}
}
