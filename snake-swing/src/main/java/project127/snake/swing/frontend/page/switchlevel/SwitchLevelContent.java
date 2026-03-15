package project127.snake.swing.frontend.page.switchlevel;

import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import project127.snake.swing.frontend.LookProvider;
import project127.snake.swing.frontend.LookProvider.ColorOf;
import project127.snake.swing.frontend.PaginationProvider.Page;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;
import project127.snake.swing.frontend.Themeable;
import project127.snake.swing.frontend.UtilityProvider;
import project127.snake.swing.frontend.UtilityProvider.FontSize;
import project127.snake.swing.snake.SnakeProvider;
import project127.snake.swing.snake.SnakeProvider.Level;

/**
 * The content of the SwitchLevel page, which has 6 buttons, that can be clicked
 * to switch to one of the six Snake levels: Classic, Volcano, Galaxy, Ocean,
 * Mountain, Sky.
 */
public class SwitchLevelContent extends StatefulPanel implements Themeable {

    private JButton classicBtn;
    private JButton volcanoBtn;
    private JButton galaxyBtn;
    private JButton oceanBtn;
    private JButton mountainBtn;
    private JButton skyBtn;

    /**
     * Initialize the Stateful SwitchLevelContent with a state provider.
     * 
     * @param state StateProvider state.
     */
    public SwitchLevelContent(StateProvider state) {
        super(state);

        UtilityProvider utility = this.state.getUtilityProvider();

        this.classicBtn = utility.createJButton(
                "Classic",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.CLASSIC);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });
        this.volcanoBtn = utility.createJButton(
                "Volcano",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.VOLCANO);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });
        this.galaxyBtn = utility.createJButton(
                "Galaxy",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.GALAXY);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });
        this.oceanBtn = utility.createJButton(
                "Ocean",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.OCEAN);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });
        this.mountainBtn = utility.createJButton(
                "Mountain",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.MOUNTAIN);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });
        this.skyBtn = utility.createJButton(
                "Sky",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getSnakeProvider().switchLevel(Level.SKY);
                        state.getPaginationProvider().switchPage(Page.GAME);
                    }
                });

        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.VERTICAL;
        constraints.gridheight = 1;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(5, 5, 5, 5);

        constraints.gridx = 0;
        constraints.gridy = 0;
        this.add(this.classicBtn, constraints);
        constraints.gridx = 0;
        constraints.gridy = 1;
        this.add(this.volcanoBtn, constraints);
        constraints.gridx = 0;
        constraints.gridy = 2;
        this.add(this.galaxyBtn, constraints);
        constraints.gridx = 0;
        constraints.gridy = 3;
        this.add(this.oceanBtn, constraints);
        constraints.gridx = 0;
        constraints.gridy = 4;
        this.add(this.mountainBtn, constraints);
        constraints.gridx = 0;
        constraints.gridy = 5;
        this.add(this.skyBtn, constraints);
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
        SnakeProvider snake = this.state.getSnakeProvider();
        this.classicBtn.setText("Classic [Easy] [Highscore: "
                + snake.getHighscore(Level.CLASSIC) + "]");
        this.volcanoBtn.setText("Volcano [Easy] [Highscore: "
                + snake.getHighscore(Level.VOLCANO) + "]");
        this.galaxyBtn.setText("Galaxy [Medium] [Highscore: "
                + snake.getHighscore(Level.GALAXY) + "]");
        this.oceanBtn.setText("Ocean [Medium] [Highscore: "
                + snake.getHighscore(Level.OCEAN) + "]");
        this.mountainBtn
                .setText("Mountain [Hard] [Highscore: " + snake.getHighscore(Level.MOUNTAIN) + "]");
        this.skyBtn.setText("Sky [Hard] [Highscore: " + snake.getHighscore(Level.SKY) + "]");

        LookProvider look = this.state.getLookProvider();
        this.setBackground(look.get(ColorOf.CONTENT_BACKGROUND));
        this.classicBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.volcanoBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.galaxyBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.oceanBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.mountainBtn
                .setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.skyBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.classicBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.volcanoBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.galaxyBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.oceanBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.mountainBtn
                .setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.skyBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));

    }

}
