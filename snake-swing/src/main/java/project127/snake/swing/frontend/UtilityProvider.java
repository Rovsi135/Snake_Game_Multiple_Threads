package project127.snake.swing.frontend;

import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * UtilityProvider interface to be used by StatefulPanels for creating
 * JComponents like buttons and labels. Also used for managing font size.
 */
public interface UtilityProvider {

    /**
     * Font size.
     */
    public enum FontSize {
        TINY,
        SMALL,
        MEDIUM,
        BIG,
        LARGE,
    }

    Font getFont(FontSize size);

    JButton createJButton(String text, FontSize size, ActionListener actionListener);

    JLabel createJLabel(String text, FontSize size, int horizontalAlignment);
}
