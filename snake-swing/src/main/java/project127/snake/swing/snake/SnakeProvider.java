package project127.snake.swing.snake;

import project127.snake.headless.CoreSnapshot;

/**
 * Implementations of this interface will be used by StatefulPanels to render
 * the Snake's core state.
 */
public interface SnakeProvider {
    /**
     * Levels of Snake.
     */
    public enum Level {
        CLASSIC,
        VOLCANO,
        GALAXY,
        OCEAN,
        MOUNTAIN,
        SKY
    }

    /**
     * Start the game thread.
     */
    void start();

    /**
     * Get the current level of the Snake core.
     * 
     * @return Current level of Snake.
     */
    Level getLevel();

    /**
     * Switch Snake level.
     * 
     * @param level Level to switch to.
     */
    void switchLevel(Level level);

    /**
     * Get the highscore associated with the current level.
     * 
     * @return Highscore of the current level.
     */
    Integer getHighscore();

    /**
     * Get the highscore of the specified level.
     * 
     * @param level Level of Snake.
     * @return Highscore of the given level of Snake.
     */
    Integer getHighscore(Level level);

    /**
     * Get a snapshot of the state of the Snake's core.
     * 
     * @return Snapshot of the state of the Snake's core.
     */
    CoreSnapshot getCoreSnapshot();
}
