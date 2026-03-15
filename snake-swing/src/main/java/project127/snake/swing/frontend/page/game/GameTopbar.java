package project127.snake.swing.frontend.page.game;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.frontend.LookProvider;
import project127.snake.swing.frontend.LookProvider.ColorOf;
import project127.snake.swing.frontend.PaginationProvider.Page;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;
import project127.snake.swing.frontend.Themeable;
import project127.snake.swing.frontend.UtilityProvider;
import project127.snake.swing.frontend.UtilityProvider.FontSize;

/**
 * Top bar of the Game Page. Shows information about the game, such as Level,
 * Score, Highscore and two buttons that go to the other two pages: How to Play
 * and Switch Levels.
 */
public class GameTopbar extends StatefulPanel implements Themeable {

    private JLabel nameOfGame;
    private JLabel score;
    private JLabel highscore;
    private JLabel spacer;
    private JButton howToPlayBtn;
    private JButton switchLevelBtn;

    /**
     * Initialize the Stateful GameTopbar with a state provider.
     * 
     * @param state StateProvider state.
     */
    public GameTopbar(StateProvider state) {
        super(state);
        this.setPreferredSize(new Dimension(300, 100));

        UtilityProvider utility = this.state.getUtilityProvider();
        this.nameOfGame = utility.createJLabel("[Snake]", FontSize.MEDIUM, JLabel.CENTER);
        this.score = utility.createJLabel("[Score: ]", FontSize.MEDIUM, JLabel.CENTER);
        this.highscore = utility.createJLabel("[Highscore: ]", FontSize.MEDIUM, JLabel.CENTER);
        this.spacer = utility.createJLabel("", FontSize.MEDIUM, JLabel.CENTER);
        this.howToPlayBtn = utility.createJButton(
                "How to play?",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getPaginationProvider().switchPage(Page.HOW_TO_PLAY);
                    }
                });
        this.switchLevelBtn = utility.createJButton(
                "Switch level",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getPaginationProvider().switchPage(Page.SWITCH_LEVEL);
                    }
                });

        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.gridheight = 1;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(0, 5, 0, 5);

        constraints.gridheight = 2;
        constraints.weightx = 1;
        constraints.gridx = 0;
        constraints.gridy = 0;
        this.add(this.nameOfGame, constraints);

        constraints.gridheight = 1;
        constraints.weightx = 1;
        constraints.gridx = 1;
        constraints.gridy = 0;
        this.add(this.score, constraints);
        constraints.weightx = 1;
        constraints.gridx = 1;
        constraints.gridy = 1;
        this.add(this.highscore, constraints);

        constraints.gridheight = 2;
        constraints.weightx = 100;
        constraints.gridx = 2;
        constraints.gridy = 0;
        this.add(this.spacer, constraints);

        constraints.weightx = 1;
        constraints.gridx = 3;
        constraints.gridy = 0;
        this.add(this.howToPlayBtn, constraints);
        constraints.weightx = 1;
        constraints.gridx = 4;
        constraints.gridy = 0;
        this.add(this.switchLevelBtn, constraints);
    }

    /**
     * Overriden paint component method.
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        updateLabels();
        updateLook();
    }

    /**
     * Keep labels up-to-date with information about the level, score and highscore.
     */
    private void updateLabels() {
        CoreSnapshot snapshot = this.state.getSnakeProvider().getCoreSnapshot();
        this.nameOfGame.setText("[Snake: "
                + this.state.getSnakeProvider().getLevel().toString() + "]");
        this.score.setText("[Score: "
                + snapshot.getFragments() + "]");
        this.highscore.setText("[Highscore: "
                + this.state.getSnakeProvider().getHighscore() + "]");
    }

    @Override
    public void updateLook() {
        UtilityProvider utility = this.state.getUtilityProvider();
        Font smallFont = utility.getFont(FontSize.SMALL);
        Font mediumFont = utility.getFont(FontSize.MEDIUM);
        if (this.getSize().width < 1200) {
            this.nameOfGame.setFont(smallFont);
            this.score.setFont(smallFont);
            this.highscore.setFont(smallFont);
            this.spacer.setFont(smallFont);
            this.howToPlayBtn.setFont(smallFont);
            this.switchLevelBtn.setFont(smallFont);
        } else {
            this.nameOfGame.setFont(mediumFont);
            this.score.setFont(mediumFont);
            this.highscore.setFont(mediumFont);
            this.spacer.setFont(mediumFont);
            this.howToPlayBtn.setFont(mediumFont);
            this.switchLevelBtn.setFont(mediumFont);
        }

        LookProvider look = this.state.getLookProvider();
        this.nameOfGame.setForeground(look.get(ColorOf.LABEL_FOREGROUND));
        this.score.setForeground(look.get(ColorOf.LABEL_FOREGROUND));
        this.highscore.setForeground(look.get(ColorOf.LABEL_FOREGROUND));

        this.howToPlayBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
        this.switchLevelBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));

        this.howToPlayBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.switchLevelBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));

        this.nameOfGame.setBackground(look.get(ColorOf.TOPBAR_BACKGROUND));
        this.score.setBackground(look.get(ColorOf.TOPBAR_BACKGROUND));
        this.highscore.setBackground(look.get(ColorOf.TOPBAR_BACKGROUND));

        this.setBackground(look.get(ColorOf.TOPBAR_BACKGROUND));
    }

}
