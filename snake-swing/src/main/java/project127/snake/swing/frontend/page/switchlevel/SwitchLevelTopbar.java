package project127.snake.swing.frontend.page.switchlevel;

import java.awt.Dimension;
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

/**
 * Topbar of the SwitchLevel page which has a button bringing you back to the
 * Game page.
 */
public class SwitchLevelTopbar extends StatefulPanel implements Themeable {

    private JButton backBtn;

    /**
     * Initialize the Stateful SwitchLevelTopbar with a state provider.
     * 
     * @param state StateProvider state.
     */
    public SwitchLevelTopbar(StateProvider state) {
        super(state);
        this.setPreferredSize(new Dimension(300, 100));

        UtilityProvider utility = this.state.getUtilityProvider();
        this.backBtn = utility.createJButton(
                "Back",
                FontSize.MEDIUM,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        state.getPaginationProvider().switchPage(Page.GAME);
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
        constraints.gridx = 0;
        constraints.gridy = 0;
        this.add(backBtn, constraints);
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
        this.setBackground(look.get(ColorOf.TOPBAR_BACKGROUND));
        this.backBtn.setBackground(look.get(ColorOf.BUTTON_BACKGROUND));
        this.backBtn.setForeground(look.get(ColorOf.BUTTON_FOREGROUND));
    }

}
