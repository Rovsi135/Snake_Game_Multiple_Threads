package project127.snake.swing.frontend.page.howtoplay;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JTextArea;
import project127.snake.swing.frontend.LookProvider;
import project127.snake.swing.frontend.LookProvider.ColorOf;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;
import project127.snake.swing.frontend.Themeable;
import project127.snake.swing.frontend.UtilityProvider.FontSize;

/**
 * Content of the HowToPlay page which has a text area explaining how the game
 * works.
 */
public class HowToPlayContent extends StatefulPanel implements Themeable {

    JTextArea textArea;

    /**
     * Initialize the Stateful HowToPlayContent with a state provider.
     * 
     * @param state StateProvider state.
     */
    public HowToPlayContent(StateProvider state) {
        super(state);

        String text = """
                You play as a snake that gets longer the more it eats.

                You win the game when you fill the grid.

                Changing directions:
                - Up: W key or Up arrow key;
                - Down: S key or Down arrow key;
                - Right: D key or Right arrow key;
                - Left: A key or Left arrow key.

                Other controls:
                - Pause: Space or Escape;
                - Restart: R key.""";

        this.textArea = new JTextArea();
        this.textArea.setEditable(false);
        this.textArea.setFont(this.state.getUtilityProvider().getFont(FontSize.MEDIUM));
        this.textArea.setWrapStyleWord(true);
        this.textArea.setLineWrap(true);
        this.textArea.setMinimumSize(new Dimension(750, 750));
        this.textArea.setMaximumSize(new Dimension(750, 750));
        this.textArea.setText(text);

        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.gridheight = 1;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(5, 5, 5, 5);

        constraints.gridx = 0;
        constraints.gridy = 0;
        this.add(this.textArea, constraints);
    }

    /**
     * Implement custom rendering logic in paintComponent.
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        updateLook();
    }

    @Override
    public void updateLook() {
        LookProvider look = this.state.getLookProvider();
        this.setBackground(look.get(ColorOf.CONTENT_BACKGROUND));
        this.textArea.setBackground(look.get(ColorOf.CONTENT_BACKGROUND));
        this.textArea.setCaretColor(look.get(ColorOf.CONTENT_BACKGROUND));
        this.textArea.setForeground(look.get(ColorOf.LABEL_FOREGROUND));
    }
}
