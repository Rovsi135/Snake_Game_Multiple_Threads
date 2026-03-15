package project127.snake.headless;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * snake-headless tests.
 */
public class SnakeTests {
    @Test
    void testCoreSnapshot() {
        Core snakeCore = new Core(new InputProvider() {
            public FragmentDirection consume() {
                return FragmentDirection.LEFT;
            }

            public void clear() {
                return;
            }
        });
        snakeCore.restartGame();
        assertNotNull(snakeCore.createSnapshot());
    }

    @Test
    void testCorePause() {
        Core snakeCore = new Core(new InputProvider() {
            public FragmentDirection consume() {
                return FragmentDirection.RIGHT;
            }

            public void clear() {
                return;
            }
        });
        assertNotNull(snakeCore.pause());
    }

    @Test
    void testCoreUnpause() {
        Core snakeCore = new Core(new InputProvider() {
            public FragmentDirection consume() {
                return FragmentDirection.RIGHT;
            }

            public void clear() {
                return;
            }
        });
        assertNotNull(snakeCore.unpause());
    }
}
