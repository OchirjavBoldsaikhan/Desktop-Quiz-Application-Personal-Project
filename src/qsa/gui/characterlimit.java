
package qsa.gui;

import javax.swing.*;
import javax.swing.text.*;

public class characterlimit {

    // Universal method to set character limit
    public static void setCharacterLimit(JComponent component, int limit) {
        if (component instanceof JTextField) {
            setTextFieldLimit((JTextField) component, limit);
        } else if (component instanceof JPasswordField) {
            setPasswordFieldLimit((JPasswordField) component, limit);
        } else if (component instanceof JTextArea) {
            setTextAreaLimit((JTextArea) component, limit);
        }
    }

    // Method to set character limit for JTextField
    private static void setTextFieldLimit(JTextField textField, int limit) {
        PlainDocument doc = (PlainDocument) textField.getDocument();
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() <= limit) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String string, AttributeSet attrs) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() - length <= limit) {
                    super.replace(fb, offset, length, string, attrs);
                }
            }
        });
    }

    // Method to set character limit for JPasswordField
    private static void setPasswordFieldLimit(JPasswordField passwordField, int limit) {
        PlainDocument doc = (PlainDocument) passwordField.getDocument();
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() <= limit) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String string, AttributeSet attrs) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() - length <= limit) {
                    super.replace(fb, offset, length, string, attrs);
                }
            }
        });
    }

    // Method to set character limit for JTextArea
    private static void setTextAreaLimit(JTextArea textArea, int limit) {
        PlainDocument doc = (PlainDocument) textArea.getDocument();
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() <= limit) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String string, AttributeSet attrs) throws BadLocationException {
                if (fb.getDocument().getLength() + string.length() - length <= limit) {
                    super.replace(fb, offset, length, string, attrs);
                }
            }
        });
    }
}

