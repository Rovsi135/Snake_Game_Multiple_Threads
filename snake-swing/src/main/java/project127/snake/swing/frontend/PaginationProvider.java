package project127.snake.swing.frontend;

/**
 * Allows for StatefulPanels to change the page of the application.
 */
public interface PaginationProvider {
    /**
     * Page of the application.
     */
    public enum Page {
        GAME,
        SWITCH_LEVEL,
        HOW_TO_PLAY
    }

    /**
     * Switch to a different page in the application.
     * 
     * @param page Page to switch to.
     */
    void switchPage(Page page);
}
