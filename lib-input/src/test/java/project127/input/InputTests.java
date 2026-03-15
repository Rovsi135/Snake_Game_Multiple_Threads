package project127.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * lib-input tests.
 */
public class InputTests {
    @Test
    void testInputDown() {
        InputManager inputManager = new InputManager(10);
        inputManager.add(InputState.DOWN);
        assertEquals(InputState.DOWN, inputManager.consume());
    }

    @Test
    void testInputUp() {
        InputManager inputManager = new InputManager(10);
        inputManager.add(InputState.UP);
        assertEquals(InputState.UP, inputManager.consume());
    }

    @Test
    void testInputRight() {
        InputManager inputManager = new InputManager(10);
        inputManager.add(InputState.RIGHT);
        assertEquals(InputState.RIGHT, inputManager.consume());
    }

    @Test
    void testInputLeft() {
        InputManager inputManager = new InputManager(10);
        inputManager.add(InputState.LEFT);
        assertEquals(InputState.LEFT, inputManager.consume());
    }

    @Test
    void testInputMultiple5() {
        InputManager inputManager = new InputManager(5);
        inputManager.add(InputState.A);
        inputManager.add(InputState.S);
        inputManager.add(InputState.R);
        inputManager.add(InputState.D);
        inputManager.add(InputState.W);
        assertEquals(InputState.A, inputManager.consume());
        assertEquals(InputState.S, inputManager.consume());
        assertEquals(InputState.R, inputManager.consume());
        assertEquals(InputState.D, inputManager.consume());
        assertEquals(InputState.W, inputManager.consume());
    }

    @Test
    void testInputNone() {
        InputManager inputManager = new InputManager(3);
        inputManager.add(InputState.LEFT);
        inputManager.clear();
        assertEquals(InputState.NONE, inputManager.consume());
    }
}
