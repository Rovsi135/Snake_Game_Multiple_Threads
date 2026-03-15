package project127.snake.swing.frontend.page.switchlevel;

import java.awt.BorderLayout;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;

/**
 * SwitchLevelPage panel containing SwitchLevelPage topbar and SwitchLevelPage
 * content.
 */
public class SwitchLevelPage extends StatefulPanel {

    private SwitchLevelTopbar topbar;
    private SwitchLevelContent content;

    /**
     * Initialize the Stateful SwitchLevelPage with a state provider.
     * 
     * @param state StateProvider state.
     */
    public SwitchLevelPage(StateProvider state) {
        super(state);
        this.setFocusable(true);

        this.topbar = new SwitchLevelTopbar(state);
        this.content = new SwitchLevelContent(state);

        this.setLayout(new BorderLayout());
        this.add(this.topbar, BorderLayout.NORTH);
        this.add(this.content, BorderLayout.CENTER);
    }

}
