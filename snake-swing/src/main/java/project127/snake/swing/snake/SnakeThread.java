package project127.snake.swing.snake;

import java.util.HashMap;
import project127.snake.headless.Core;
import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.frontend.Reactive;
import project127.snake.swing.input.InputProvider;
import project127.snake.swing.snake.SnakeProvider.Level;

/**
 * SnakeThread is the game thread of the application, which communicates with
 * the frontend through a reactive component.
 */
public class SnakeThread extends Thread {
    private final int framerate = 144;

    private Core core;
    private CoreSnapshot coreSnapshot;
    private Reactive reactive;
    private InputProvider input;
    private Level level;
    private double tickProgress;
    private double tickProgressBeforePause;

    private HashMap<Level, Integer> highscores;

    /**
     * Construct SnakeThread with a reactive frontend component.
     * 
     * @param reactive Reactive component.
     */
    public SnakeThread(Reactive reactive) {
        super();
        this.core = new Core(new SnakeInputManager(reactive.listen(6)));
        this.coreSnapshot = this.core.createSnapshot();
        this.reactive = reactive;
        this.input = reactive.listen(2);
        this.level = Level.CLASSIC;
        this.tickProgress = 0;
        this.highscores = new HashMap<Level, Integer>() {
            {
                put(Level.CLASSIC, 3);
                put(Level.GALAXY, 3);
                put(Level.MOUNTAIN, 3);
                put(Level.OCEAN, 3);
                put(Level.SKY, 3);
                put(Level.VOLCANO, 3);
            }
        };
    }

    /**
     * Run the game thread. Ensure that updates are execute as often as the
     * framerate specifies, same goes for Snake core ticks.
     */
    public void run() {
        long start = System.nanoTime();
        long lastTick = System.nanoTime();
        boolean wasPaused = false;
        while (true) {
            start = System.nanoTime();
            this.handleInput();
            if (!this.coreSnapshot.isPaused()) {
                if (wasPaused) {
                    lastTick = start - (long) (this.tickProgressBeforePause
                            * (double) (1_000_000_000 / this.coreSnapshot.getTickrate()));
                }
                for (long i = unprocessedTicks(start, lastTick); i > 0; i -= 1) {
                    this.updateSnapshot(this.core.tick());
                    this.updateHighscore(this.level, this.coreSnapshot.getFragments());
                    lastTick = System.nanoTime();
                }
                wasPaused = false;
            } else {
                wasPaused = true;
            }
            this.tickProgress = this.calculateTickProgress(lastTick);
            this.reactive.update(this.coreSnapshot, this.tickProgress);
            long elapsed = elapsedSinceInNs(start);
            long toSleep = nsToMs(Math.max(ratePerNs(framerate) - elapsed, 1_000_000));
            try {
                Thread.sleep(toSleep);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Switch the level of the Snake core and update the look and feel of the
     * application.
     * 
     * @param level Level to switch to.
     */
    public void switchLevel(Level level) {
        this.updateSnapshot(switch (level) {
            case CLASSIC -> this.core.newGame(5, 6, 6, false, false, 3);
            case VOLCANO -> this.core.newGame(7, 8, 12, false, false, 3);
            case GALAXY -> this.core.newGame(10, 12, 12, false, false, 3);
            case OCEAN -> this.core.newGame(10, 10, 8, false, false, 3);
            case MOUNTAIN -> this.core.newGame(12, 16, 10, false, false, 3);
            case SKY -> this.core.newGame(15, 15, 15, false, false, 3);
            default -> this.core.restartGame();
        });
        this.level = level;
        this.reactive.switchedToLevel(level);
    }

    public Level getLevel() {
        return this.level;
    }

    public CoreSnapshot getCoreSnapshot() {
        return this.coreSnapshot;
    }

    /**
     * Returns the highscore of the given level.
     * 
     * @param level Level of Snake.
     * @return The highscore of the level given.
     */
    public int getHighscore(Level level) {
        Integer highscore = this.highscores.get(level);
        if (highscore == null) {
            return 0;
        }
        return highscore;
    }

    private void updateHighscore(Level level, int score) {
        Integer highscore = this.highscores.get(level);
        if (highscore == null) {
            this.highscores.put(level, score);
            return;
        }
        if (highscore < score) {
            this.highscores.put(level, score);
        }
    }

    private void updateSnapshot(CoreSnapshot snapshot) {
        this.coreSnapshot = snapshot;
    }

    private void handleInput() {
        switch (this.input.consume()) {
            case SPACE, ESCAPE:
                if (this.coreSnapshot.isGameOver()) {
                    this.tickProgressBeforePause = 0;
                    this.tickProgress = 0;
                    this.updateSnapshot(this.core.restartGame());
                } else {
                    if (this.coreSnapshot.isPaused()) {
                        this.updateSnapshot(this.core.unpause());
                    } else {
                        this.tickProgressBeforePause = this.tickProgress;
                        this.updateSnapshot(this.core.pause());
                    }
                }
                break;
            case R:
                this.core.restartGame();
                break;
            default:
                break;
        }
    }

    private long nsToMs(long ns) {
        return ns / 1_000_000;
    }

    private long ratePerMs(long rate) {
        return 1_000 / rate;
    }

    private long ratePerNs(long rate) {
        return 1_000_000_000 / rate;
    }

    private long unprocessedTicks(long start, long lastTick) {
        return nsToMs(start - lastTick) / ratePerMs(this.coreSnapshot.getTickrate());
    }

    private long elapsedSinceInNs(long since) {
        return System.nanoTime() - since;
    }

    private double calculateTickProgress(long lastTick) {
        return (double) elapsedSinceInNs(lastTick)
                / (double) ratePerNs(this.coreSnapshot.getTickrate());
    }
}
