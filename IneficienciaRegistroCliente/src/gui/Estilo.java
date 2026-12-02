package gui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Locale;

import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/** Pequeñas utilidades para que todas las ventanas se vean y se comporten igual. */
public final class Estilo {

	public static final Color GRIS = new Color(110, 110, 110);

	private Estilo() {
	}

	/** Usa la apariencia nativa del sistema (Windows, macOS, etc.). */
	public static void iniciar() {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			// si falla, Swing usa su apariencia por defecto
		}
	}

	/** Monto con 2 decimales y punto decimal, sin depender del idioma del sistema. */
	public static String dinero(double valor) {
		return String.format(Locale.US, "%.2f", valor);
	}

	/** Convierte el texto de un campo a número aceptando coma o punto decimal. */
	public static double aDecimal(String texto) throws NumberFormatException {
		return Double.parseDouble(texto.trim().replace(',', '.'));
	}

	/** Tabla de solo lectura, una fila seleccionable, con filas más altas y anchos de columna. */
	public static void tabla(JTable t, int... anchos) {
		t.setDefaultEditor(Object.class, null);
		t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		t.setRowHeight(24);
		t.setFillsViewportHeight(true);
		t.getTableHeader().setReorderingAllowed(false);
		for (int i = 0; i < anchos.length && i < t.getColumnCount(); i++)
			t.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
	}

	/** Centra el contenido de las columnas indicadas (por posición, desde 0). */
	public static void centrar(JTable t, int... columnas) {
		alinear(t, SwingConstants.CENTER, columnas);
	}

	/** Alinea a la derecha las columnas indicadas (útil para montos). */
	public static void derecha(JTable t, int... columnas) {
		alinear(t, SwingConstants.RIGHT, columnas);
	}

	private static void alinear(JTable t, int alineacion, int... columnas) {
		DefaultTableCellRenderer r = new DefaultTableCellRenderer();
		r.setHorizontalAlignment(alineacion);
		for (int c : columnas)
			t.getColumnModel().getColumn(c).setCellRenderer(r);
	}

	/** Texto pequeño y gris para ayudas junto a los campos. */
	public static void pista(JLabel l) {
		l.setForeground(GRIS);
		l.setFont(l.getFont().deriveFont(l.getFont().getSize2D() - 1f));
	}

	/** Impide escribir más de "max" caracteres (coincide con el tamaño de la columna en MySQL). */
	public static void limitar(JTextField txt, final int max) {
		((AbstractDocument) txt.getDocument()).setDocumentFilter(new DocumentFilter() {
			@Override
			public void insertString(FilterBypass fb, int offset, String s, AttributeSet a)
					throws BadLocationException {
				if (s == null)
					return;
				int libre = max - fb.getDocument().getLength();
				if (libre <= 0)
					return;
				super.insertString(fb, offset, s.length() > libre ? s.substring(0, libre) : s, a);
			}

			@Override
			public void replace(FilterBypass fb, int offset, int len, String s, AttributeSet a)
					throws BadLocationException {
				if (s == null)
					s = "";
				int libre = max - (fb.getDocument().getLength() - len);
				if (libre < s.length())
					s = s.substring(0, Math.max(libre, 0));
				super.replace(fb, offset, len, s, a);
			}
		});
	}

	/** Un nombre válido solo tiene letras (con tildes y ñ), espacios, punto, guion o apóstrofo. Sin números. */
	public static boolean nombreValido(String texto) {
		return texto != null && texto.matches("[\\p{L}][\\p{L} .'\\-]*");
	}

	/** Impide escribir dígitos en el campo (los nombres no pueden llevar números). */
	public static void sinNumeros(JTextField txt) {
		final AbstractDocument doc = (AbstractDocument) txt.getDocument();
		final DocumentFilter anterior = doc.getDocumentFilter();
		doc.setDocumentFilter(new DocumentFilter() {
			private String limpiar(String s) {
				return s == null ? null : s.replaceAll("\\d", "");
			}

			@Override
			public void insertString(FilterBypass fb, int offset, String s, AttributeSet a)
					throws BadLocationException {
				s = limpiar(s);
				if (s == null || s.isEmpty())
					return;
				if (anterior != null)
					anterior.insertString(fb, offset, s, a);
				else
					super.insertString(fb, offset, s, a);
			}

			@Override
			public void replace(FilterBypass fb, int offset, int len, String s, AttributeSet a)
					throws BadLocationException {
				String limpio = limpiar(s);
				if (s != null && !s.isEmpty() && limpio.isEmpty())
					return; // solo habían escrito números: se ignora
				s = limpio;
				if (anterior != null)
					anterior.replace(fb, offset, len, s, a);
				else
					super.replace(fb, offset, len, s, a);
			}
		});
	}

	/** La tecla ESC cierra el diálogo. */
	public static void cerrarConEsc(final JDialog d) {
		d.getRootPane().registerKeyboardAction(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				d.dispose();
			}
		}, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
	}
}
