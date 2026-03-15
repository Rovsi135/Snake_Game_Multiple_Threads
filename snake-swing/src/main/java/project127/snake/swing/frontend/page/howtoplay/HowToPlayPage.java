package project127.snake.swing.frontend.page.howtoplay;

import java.awt.BorderLayout;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;

/**
 * HowToPlayPage panel containing HowToPlay topbar and HowToPlay content.
 */
public class HowToPlayPage extends StatefulPanel {

    private HowToPlayTopbar topbar;
    private HowToPlayContent content;

    /**
     * Initialize the Stateful HowToPlayPage with a state provider.
     * 
     * @param state StateProvider state.
     */
    public HowToPlayPage(StateProvider state) {
        super(state);
        this.setFocusable(true);

        this.topbar = new HowToPlayTopbar(state);
        this.content = new HowToPlayContent(state);

        this.setLayout(new BorderLayout());
        this.add(this.topbar, BorderLayout.NORTH);
        this.add(this.content, BorderLayout.CENTER);
    }

}
