package project127.snake.swing.frontend;

import project127.snake.swing.snake.SnakeProvider;

/**
 * Implementation for StateProvider, which allows the providers to be null so
 * they should be initilized carefully before being used by the application.
 */
public class StateManager implements StateProvider {
    private UtilityProvider utility;
    private LookProvider look;
    private SnakeProvider snake;
    private PaginationProvider pagination;

    /**
     * Initialize every provider with null.
     */
    public StateManager() {
        this.utility = null;
        this.look = null;
        this.snake = null;
        this.pagination = null;
    }

    public LookProvider getLookProvider() {
        return this.look;
    }

    public void setLookProvider(LookProvider look) {
        this.look = look;
    }

    public SnakeProvider getSnakeProvider() {
        return this.snake;
    }

    public void setSnakeProvider(SnakeProvider snake) {
        this.snake = snake;
    }

    public PaginationProvider getPaginationProvider() {
        return this.pagination;
    }

    public void setPaginationProvider(PaginationProvider pagination) {
        this.pagination = pagination;
    }

    @Override
    public UtilityProvider getUtilityProvider() {
        return this.utility;
    }

    @Override
    public void setUtilityProvider(UtilityProvider utility) {
        this.utility = utility;
    }
}
