package project127.snake.swing.frontend.main;

import java.awt.Dimension;
import javax.swing.JFrame;
import project127.snake.swing.frontend.StateProvider;

/**
 * Main frame of the application.
 */
public class MainFrame extends JFrame {
    private StateProvider state;
    private MainPanel mainPanel;

    /**
     * Initialize the MainFrame with a state provider.
     * 
     * @param state StateProvider state.
     */
    public MainFrame(StateProvider state) {
        super();
        this.state = state;

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(1280, 720));
        this.setVisible(true);

        this.mainPanel = new MainPanel(this.state);
        this.add(mainPanel);
    }
}
