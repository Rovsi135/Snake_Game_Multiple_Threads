package project127.snake.swing.frontend.main;

import java.awt.CardLayout;
import java.awt.Color;
import java.util.HashMap;
import project127.snake.swing.frontend.LookConfig;
import project127.snake.swing.frontend.LookProvider;
import project127.snake.swing.frontend.PaginationProvider;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;
import project127.snake.swing.frontend.page.game.GamePage;
import project127.snake.swing.frontend.page.howtoplay.HowToPlayPage;
import project127.snake.swing.frontend.page.switchlevel.SwitchLevelPage;

/**
 * Main panel of the application which contains the logic for pagination and
 * look providers shared between all StatefulPanels.
 */
public class MainPanel extends StatefulPanel implements PaginationProvider, LookProvider {

    private Look look;
    private CardLayout card;
    private GamePage gamePage;
    private HowToPlayPage howToPlayPage;
    private SwitchLevelPage switchLevelPage;

    /**
     * Initialize the Stateful MainPanel with a state provider.
     * 
     * @param state StateProvider state.
     */
    public MainPanel(StateProvider state) {
        super(state);
        this.look = Look.CLASSIC;
        this.state = state;
        this.state.setPaginationProvider(this);
        this.state.setLookProvider(this);

        this.card = new CardLayout();
        this.setFocusable(true);
        this.setLayout(this.card);

        this.gamePage = new GamePage(this.state);
        this.howToPlayPage = new HowToPlayPage(this.state);
        this.switchLevelPage = new SwitchLevelPage(this.state);
        this.add(gamePage, Page.GAME.toString());
        this.add(howToPlayPage, Page.HOW_TO_PLAY.toString());
        this.add(switchLevelPage, Page.SWITCH_LEVEL.toString());

        this.revalidate();
        this.repaint();
        this.switchPage(Page.GAME);
    }

    @Override
    public void switchPage(Page page) {
        switch (page) {
            case GAME:
            case HOW_TO_PLAY:
            case SWITCH_LEVEL:
                this.card.show(this, page.toString());
                break;
            default:
                break;
        }
        this.revalidate();
        this.repaint();
    }

    @Override
    public void switchLook(Look look) {
        if (look == null) {
            return;
        }
        this.look = look;
        this.revalidate();
        this.repaint();
    }

    @Override
    public Color get(ColorOf element) {
        HashMap<ColorOf, Color> theme = LookConfig.CONFIG.get(this.look);
        if (theme == null) {
            return Color.WHITE;
        }
        Color color = theme.get(element);
        if (color == null) {
            return Color.WHITE;
        }
        return color;
    }

    @Override
    public Look getLook() {
        return this.look;
    }
}
