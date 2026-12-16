package vista;

import javax.swing.text.*;
import java.awt.Toolkit;

public class SoloDecimales extends DocumentFilter {

    private boolean esValido(String texto) {
        return texto.matches("[0-9]*\\.?[0-9]{0,2}");
    }

    @Override
    public void insertString(FilterBypass fb, int offset,
            String string, AttributeSet attr)
            throws BadLocationException {

        String actual = fb.getDocument().getText(
                0, fb.getDocument().getLength()
        );

        String nuevo = new StringBuilder(actual)
                .insert(offset, string).toString();

        if (esValido(nuevo)) {
            super.insertString(fb, offset, string, attr);
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length,
            String text, AttributeSet attrs)
            throws BadLocationException {

        String actual = fb.getDocument().getText(
                0, fb.getDocument().getLength()
        );

        String nuevo = new StringBuilder(actual)
                .replace(offset, offset + length, text).toString();

        if (esValido(nuevo)) {
            super.replace(fb, offset, length, text, attrs);
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }
}