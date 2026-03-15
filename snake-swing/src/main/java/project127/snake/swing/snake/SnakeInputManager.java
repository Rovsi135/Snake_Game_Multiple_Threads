package project127.snake.swing.snake;

import project127.snake.headless.FragmentDirection;
import project127.snake.swing.input.InputProvider;
import project127.snake.swing.input.InputState;

/**
 * Implementation for the external interface of InputProvider in snake-headless.
 */
public class SnakeInputManager implements project127.snake.headless.InputProvider {

    private InputProvider inputManager;

    /**
     * Take a local input provider to implement the external InputProvider required
     * for Snake Core to function.
     * 
     * @param input Local input provider.
     */
    public SnakeInputManager(InputProvider input) {
        this.inputManager = input;
    }

    @Override
    public FragmentDirection consume() {
        return parseToDirection(this.inputManager.consume());
    }

    @Override
    public void clear() {
        this.inputManager.clear();
    }

    private FragmentDirection parseToDirection(InputState input) {
        return switch (input) {
            case A -> FragmentDirection.LEFT;
            case D -> FragmentDirection.RIGHT;
            case S -> FragmentDirection.DOWN;
            case W -> FragmentDirection.UP;
            default -> FragmentDirection.NONE;
        };
    }

}
