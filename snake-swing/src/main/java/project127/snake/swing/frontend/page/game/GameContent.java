package project127.snake.swing.frontend.page.game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.frontend.LookProvider.ColorOf;
import project127.snake.swing.frontend.LookProvider.Look;
import project127.snake.swing.frontend.Reactive;
import project127.snake.swing.frontend.SnakeRenderer;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.StatefulPanel;
import project127.snake.swing.frontend.Themeable;
import project127.snake.swing.frontend.UtilityProvider.FontSize;
import project127.snake.swing.input.InputManager;
import project127.snake.swing.input.InputProvider;
import project127.snake.swing.input.InputState;
import project127.snake.swing.snake.SnakeManager;
import project127.snake.swing.snake.SnakeProvider.Level;

/**
 * GameContent is the panel containing the content of the Game Page, namely the
 * rendered Snake core, so the snake, grid and apple, as well as messages such
 * as, game over, paused, press key to start.
 */
public class GameContent extends StatefulPanel implements Themeable, Reactive {

    private ArrayList<WeakReference<InputProvider>> inputProviders = new ArrayList<>();

    // Render-related
    private CoreSnapshot coreSnapshot;
    private double tickProgress;
    private Semaphore waitGroupUpdate = new Semaphore(1);
    private Semaphore waitGroupRender = new Semaphore(1);
    private double tickProgressWhilePaused;

    private JLabel pressToStart;
    private JLabel paused;
    private JLabel pressToUnpause;
    private JLabel gameOver;
    private JLabel score;
    private JLabel pressToRestart;

    /**
     * Initialize the Stateful GameContent with a state provider.
     * 
     * @param state StateProvider state.
     */
    public GameContent(StateProvider state) {
        super(state);
        this.state.setSnakeProvider(new SnakeManager(this));

        this.pressToStart = this.state.getUtilityProvider().createJLabel(
                "Press ESC/Space to start.",
                FontSize.MEDIUM,
                JLabel.CENTER);
        this.paused = this.state.getUtilityProvider().createJLabel(
                "PAUSED",
                FontSize.BIG,
                JLabel.CENTER);
        this.pressToUnpause = this.state.getUtilityProvider().createJLabel(
                "Press ESC/Space to unpause.",
                FontSize.MEDIUM,
                JLabel.CENTER);
        this.gameOver = this.state.getUtilityProvider().createJLabel(
                "GAME OVER",
                FontSize.LARGE,
                JLabel.CENTER);
        this.score = this.state.getUtilityProvider().createJLabel(
                "Score: ",
                FontSize.BIG,
                JLabel.CENTER);
        this.pressToRestart = this.state.getUtilityProvider().createJLabel(
                "Press ESC/Space/R to restart.",
                FontSize.MEDIUM,
                JLabel.CENTER);

        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.VERTICAL;
        constraints.gridheight = 1;
        constraints.gridwidth = 1;

        constraints.gridx = 0;
        constraints.gridy = 0;
        this.add(this.paused, constraints);

        constraints.gridx = 0;
        constraints.gridy = 1;
        this.add(this.pressToUnpause, constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        this.add(this.gameOver, constraints);

        constraints.gridx = 0;
        constraints.gridy = 3;
        this.add(this.score, constraints);

        constraints.gridx = 0;
        constraints.gridy = 4;
        this.add(this.pressToRestart, constraints);

        constraints.gridx = 0;
        constraints.gridy = 5;
        this.add(this.pressToStart, constraints);

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                for (WeakReference<InputProvider> inputProvider : inputProviders) {
                    InputState key = switch (e.getKeyCode()) {
                        case KeyEvent.VK_ESCAPE -> InputState.ESCAPE;
                        case KeyEvent.VK_SPACE -> InputState.SPACE;
                        case KeyEvent.VK_R -> InputState.R;
                        case KeyEvent.VK_LEFT -> InputState.LEFT;
                        case KeyEvent.VK_RIGHT -> InputState.RIGHT;
                        case KeyEvent.VK_UP -> InputState.UP;
                        case KeyEvent.VK_DOWN -> InputState.DOWN;
                        case KeyEvent.VK_A -> InputState.A;
                        case KeyEvent.VK_D -> InputState.D;
                        case KeyEvent.VK_W -> InputState.W;
                        case KeyEvent.VK_S -> InputState.S;
                        default -> null;
                    };
                    inputProvider.get().add(key);
                }
            }
        });

        this.setAllLabels(false);
        this.setStart(true);
    }

    private void updateLabels() {
        this.setAllLabels(false);

        if (coreSnapshot.getTicks() == 0 && coreSnapshot.isPaused()) {
            this.setStart(true);
            return;
        }

        if (coreSnapshot.isGameOver()) {
            this.score.setText("Score: " + this.coreSnapshot.getFragments());
            this.setGameOver(true);
            return;
        }

        if (coreSnapshot.isPaused()) {
            this.setPaused(true);
            return;
        }

        this.tickProgressWhilePaused = this.tickProgress;
    }

    private void setAllLabels(boolean flag) {
        this.setStart(flag);
        this.setPaused(flag);
        this.setGameOver(flag);
    }

    private void setStart(boolean flag) {
        this.pressToStart.setVisible(flag);
    }

    private void setPaused(boolean flag) {
        this.paused.setVisible(flag);
        this.pressToUnpause.setVisible(flag);
    }

    private void setGameOver(boolean flag) {
        this.gameOver.setVisible(flag);
        this.score.setVisible(flag);
        this.pressToRestart.setVisible(flag);
    }

    /**
     * Implement custom rendering logic in paintComponent.
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        this.updateFocus();
        this.updateLook();

        if (this.coreSnapshot != null) {
            this.updateLabels();

            double actualTickProgress = (this.coreSnapshot.isGameOver()
                    || this.coreSnapshot.isPaused())
                            ? this.tickProgressWhilePaused
                            : this.tickProgress;
            SnakeRenderer.render(
                    this.state.getLookProvider(),
                    g,
                    this.getSize(),
                    this.coreSnapshot,
                    actualTickProgress);

            Toolkit.getDefaultToolkit().sync();
        }

        if (waitGroupRender.availablePermits() == 0) {
            waitGroupRender.release();
        }
    }

    private void renderSync() {
        waitGroupRender.acquireUninterruptibly();
        this.revalidate();
        this.getParent().repaint();
        waitGroupRender.acquireUninterruptibly();
        waitGroupRender.release();
    }

    private void updateFocus() {
        if (SwingUtilities.getWindowAncestor(this).isActive()
                && this.isShowing() && !this.hasFocus()) {
            this.requestFocus();
        }
    }

    @Override
    public void updateLook() {
        Color labelForeground = this.state.getLookProvider().get(ColorOf.LABEL_FOREGROUND);
        Color topBackground = this.state.getLookProvider().get(ColorOf.TOPBAR_BACKGROUND);
        this.pressToStart.setForeground(labelForeground);
        this.paused.setForeground(labelForeground);
        this.pressToUnpause.setForeground(labelForeground);
        this.gameOver.setForeground(labelForeground);
        this.score.setForeground(labelForeground);
        this.pressToRestart.setForeground(labelForeground);
        this.pressToStart.setBackground(topBackground);
        this.paused.setBackground(topBackground);
        this.pressToUnpause.setBackground(topBackground);
        this.gameOver.setBackground(topBackground);
        this.score.setBackground(topBackground);
        this.pressToRestart.setBackground(topBackground);
        this.setBackground(this.state.getLookProvider().get(ColorOf.CONTENT_BACKGROUND));
    }

    @Override
    public void update(CoreSnapshot snapshot, double tickProgress) {
        this.waitGroupUpdate.acquireUninterruptibly();
        this.coreSnapshot = snapshot;
        this.tickProgress = tickProgress;
        this.renderSync();
        this.waitGroupUpdate.release();
    }

    @Override
    public InputProvider listen(int capacity) {
        InputProvider inputProvider = new InputManager(capacity);
        this.inputProviders.add(new WeakReference<InputProvider>(inputProvider));
        return inputProvider;
    }

    @Override
    public void switchedToLevel(Level level) {
        this.state.getLookProvider().switchLook(switch (level) {
            case CLASSIC -> Look.CLASSIC;
            case GALAXY -> Look.GALAXY;
            case MOUNTAIN -> Look.MOUNTAIN;
            case OCEAN -> Look.OCEAN;
            case SKY -> Look.SKY;
            case VOLCANO -> Look.VOLCANO;
            default -> Look.CLASSIC;
        });
    }

}
