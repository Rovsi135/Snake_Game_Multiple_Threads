package project127.snake.swing.frontend;

import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * Implementation for the UtilityProvider interface to be used by
 * StatefulPanels.
 */
public class UtilityManager implements UtilityProvider {

    private static final Font FONT = new Font(Font.MONOSPACED, Font.BOLD, 16);

    private float getFontSize(FontSize size) {
        return switch (size) {
            case TINY -> 16f;
            case SMALL -> 24f;
            case MEDIUM -> 32f;
            case BIG -> 48f;
            case LARGE -> 96f;
            default -> 32f;
        };
    }

    @Override
    public Font getFont(FontSize size) {
        return FONT.deriveFont(getFontSize(size));
    }

    @Override
    public JButton createJButton(String text, FontSize size, ActionListener actionListener) {
        JButton button = new JButton();

        button.setText(text);
        button.setFont(getFont(size));
        button.addActionListener(actionListener);

        return button;
    }

    @Override
    public JLabel createJLabel(String text, FontSize size, int horizontalAlignment) {
        JLabel label = new JLabel(text, horizontalAlignment);

        label.setOpaque(true);
        label.setFont(getFont(size));

        return label;
    }

}
