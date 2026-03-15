package project127.snake.swing.frontend.page.game;

import java.awt.BorderLayout;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;

/**
 * GamePage panel containing GamePage topbar and GamePage content.
 */
public class GamePage extends StatefulPanel {

    private GameTopbar topbar;
    private GameContent content;

    /**
     * Initialize the Stateful GamePage with a state provider.
     * 
     * @param state StateProvider state.
     */
    public GamePage(StateProvider state) {
        super(state);
        this.setFocusable(true);

        this.topbar = new GameTopbar(state);
        this.content = new GameContent(state);

        this.setLayout(new BorderLayout());
        this.add(this.topbar, BorderLayout.NORTH);
        this.add(this.content, BorderLayout.CENTER);
    }

}
