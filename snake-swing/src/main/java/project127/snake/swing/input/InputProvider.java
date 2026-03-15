package project127.snake.swing.input;

/**
 * Implementations of this interface will be used by StatefulPanels to get
 * information about keyboard input from the user.
 */
public interface InputProvider {
    /**
     * Add input to the input provider.
     * 
     * @param input External input to be added to the input provider's internal
     *              queue.
     */
    void add(InputState input);

    /**
     * Consume an input from the input provider.
     * 
     * @return Input state from the input provider's internal queue.
     */
    InputState consume();

    /**
     * Clear the input provider's internal queue.
     */
    void clear();
}
