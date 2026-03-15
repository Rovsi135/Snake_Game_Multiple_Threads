package project127.snake.swing.frontend;

import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.input.InputProvider;
import project127.snake.swing.snake.SnakeProvider.Level;

/**
 * Reactive JComponents can react to changes coming from a separate game thread.
 */
public interface Reactive {
    /**
     * Prompt a rerender from a game thread.
     * 
     * @param snapshot     Snapshot of a Snake's core.
     * @param tickProgress Tick progress from a game thread.
     */
    void update(CoreSnapshot snapshot, double tickProgress);

    /**
     * Switch to a different Snake level.
     * 
     * @param level Level to switch to.
     */
    void switchedToLevel(Level level);

    /**
     * Create an input provider that the reactive JComponent will supply with input.
     * 
     * @param capacity Capacity of the input provider.
     * @return Input provider.
     */
    InputProvider listen(int capacity);
}
