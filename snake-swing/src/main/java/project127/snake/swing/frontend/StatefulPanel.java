package project127.snake.swing.frontend;

import javax.swing.JPanel;

/**
 * StatefulPanels have a shared StateProvider object meant to simplify
 * application workflow.
 */
public abstract class StatefulPanel extends JPanel {

    protected StateProvider state;

    /**
     * Initialize with an external StateProvider.
     * 
     * @param state External StateProvider.
     */
    public StatefulPanel(StateProvider state) {
        super();
        this.state = state;
    }

}
