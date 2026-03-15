package project127.snake.swing.frontend;

import project127.snake.swing.snake.SnakeProvider;

/**
 * StateProvider is used by all StatefulPanels to simplify the applications
 * workflow.
 */
public interface StateProvider {
    /**
     * Getters and setters for providers of services for StatefulPanels.
     */

    UtilityProvider getUtilityProvider();

    void setUtilityProvider(UtilityProvider utility);

    LookProvider getLookProvider();

    void setLookProvider(LookProvider look);

    SnakeProvider getSnakeProvider();

    void setSnakeProvider(SnakeProvider snake);

    PaginationProvider getPaginationProvider();

    void setPaginationProvider(PaginationProvider pagination);

}
