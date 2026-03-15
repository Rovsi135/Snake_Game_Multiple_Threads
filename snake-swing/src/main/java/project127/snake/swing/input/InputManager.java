package project127.snake.swing.input;

/**
 * The default InputProvider implementaion of the snake-swing.
 */
public class InputManager implements InputProvider {

    private project127.input.InputManager inputManager;

    public InputManager(int capacity) {
        this.inputManager = new project127.input.InputManager(capacity);
    }

    @Override
    public void add(InputState input) {
        if (input == null) {
            return;
        }
        this.inputManager.add(parseLocalToExternal(input));
    }

    @Override
    public InputState consume() {
        return parseExternalToLocal(this.inputManager.consume());
    }

    @Override
    public void clear() {
        this.inputManager.clear();
    }

    private project127.input.InputState parseLocalToExternal(
            InputState input) {
        return switch (input) {
            case A -> project127.input.InputState.A;
            case D -> project127.input.InputState.D;
            case ESCAPE -> project127.input.InputState.ESCAPE;
            case NONE -> project127.input.InputState.NONE;
            case R -> project127.input.InputState.R;
            case S -> project127.input.InputState.S;
            case SPACE -> project127.input.InputState.SPACE;
            case W -> project127.input.InputState.W;
            case UP -> project127.input.InputState.UP;
            case DOWN -> project127.input.InputState.DOWN;
            case RIGHT -> project127.input.InputState.RIGHT;
            case LEFT -> project127.input.InputState.LEFT;
            default -> project127.input.InputState.NONE;
        };
    }

    private InputState parseExternalToLocal(
            project127.input.InputState input) {
        return switch (input) {
            case A -> InputState.A;
            case D -> InputState.D;
            case ESCAPE -> InputState.ESCAPE;
            case NONE -> InputState.NONE;
            case R -> InputState.R;
            case S -> InputState.S;
            case SPACE -> InputState.SPACE;
            case W -> InputState.W;
            case UP -> InputState.UP;
            case DOWN -> InputState.DOWN;
            case RIGHT -> InputState.RIGHT;
            case LEFT -> InputState.LEFT;
            default -> InputState.NONE;
        };
    }

}
