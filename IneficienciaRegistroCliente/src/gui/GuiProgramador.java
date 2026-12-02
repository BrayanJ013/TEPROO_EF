package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GuiProgramador extends JDialog implements ItemListener, ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JComboBox cboProgramador;
	private JLabel lblNewLabel_1;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GuiProgramador dialog = new GuiProgramador();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GuiProgramador() {
		setTitle("Programadores");
		setBounds(100, 100, 339, 551);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			lblNewLabel = new JLabel("");
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/brayan.jpg")));
			lblNewLabel.setBounds(10, 49, 291, 392);
			contentPanel.add(lblNewLabel);
		}
		{
			cboProgramador = new JComboBox();
			cboProgramador.addItemListener(this);
			cboProgramador.setModel(new DefaultComboBoxModel(new String[] {"Gomez Navarro Brayan Junior", "Diaz Galicia Diego Ernesto", "Estrada Rios Misael Giankarly", "Romero Meza Luis Piero", "Parreño Aldave Renato Aldair"}));
			cboProgramador.setBounds(10, 10, 254, 20);
			contentPanel.add(cboProgramador);
		}
		{
			lblNewLabel_1 = new JLabel("Código:");
			lblNewLabel_1.setBounds(10, 451, 217, 12);
			contentPanel.add(lblNewLabel_1);
		}
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(this);
			btnCerrar.setBounds(108, 484, 84, 20);
			contentPanel.add(btnCerrar);
		}
	}
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboProgramador) {
			do_cboProgramador_itemStateChanged(e);
		}
	}
	protected void do_cboProgramador_itemStateChanged(ItemEvent e) {
		int posi = cboProgramador.getSelectedIndex();
		switch (posi) {
		case 0:
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/brayan.jpg")));
			lblNewLabel_1.setText("Código: N00459247");
			break;
		case 1:
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/diego.jpg")));
			lblNewLabel_1.setText("Código: N00436177");
			break;
		case 2:
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/misael.jpg")));
			lblNewLabel_1.setText("Código: N00346650");
			break;
		case 3:
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/luis.jpg")));
			lblNewLabel_1.setText("Código: N00450536");
			break;
		default:
			lblNewLabel.setIcon(new ImageIcon(GuiProgramador.class.getResource("/programador/renato.jpg")));
			lblNewLabel_1.setText("Código: N00461684");
			break;
		}
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			do_btnCerrar_actionPerformed(e);
		}
	}
	protected void do_btnCerrar_actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			dispose();
		}
	}
}
