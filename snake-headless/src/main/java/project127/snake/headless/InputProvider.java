package project127.snake.headless;

/**
 * Input provider interface for the Snake game's core.
 */
public interface InputProvider {
    /**
     * Get a direction input.
     * 
     * @return Direction of the fragment.
     */
    FragmentDirection consume();

    /**
     * Clear the FragmentDirection buffer.
     */
    void clear();
}
