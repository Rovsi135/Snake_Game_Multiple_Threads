package project127.snake.swing.frontend;

import java.awt.Color;

/**
 * Provides the look and feel to StatefulPanels.
 */
public interface LookProvider {
    /**
     * Names for looks of the application, based on Snake levels.
     */
    public enum Look {
        CLASSIC,
        VOLCANO,
        GALAXY,
        OCEAN,
        MOUNTAIN,
        SKY
    }

    /**
     * Used for resolving the color config of JComponents.
     */
    public enum ColorOf {
        BUTTON_FOREGROUND,
        BUTTON_BACKGROUND,

        LABEL_FOREGROUND,

        TOPBAR_BACKGROUND,
        CONTENT_BACKGROUND,

        SNAKE_GRID_EVEN,
        SNAKE_GRID_ODD,

        SNAKE_FRAGMENT_UP,
        SNAKE_FRAGMENT_DOWN,
        SNAKE_FRAGMENT_RIGHT,
        SNAKE_FRAGMENT_LEFT,

        SNAKE_APPLE,
    }

    /**
     * Get the current look of the look provider.
     * 
     * @return Look of the look provider.
     */
    Look getLook();

    /**
     * Switch to a different look.
     * 
     * @param look Look to switch to.
     */
    void switchLook(Look look);

    /**
     * Get a color in the selected look.
     * 
     * @param element Which element's color.
     * @return Color of the element.
     */
    Color get(ColorOf element);

}
