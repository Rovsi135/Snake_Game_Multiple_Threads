package project127.snake.swing;

import project127.snake.swing.frontend.StateManager;
import project127.snake.swing.frontend.StateProvider;
import project127.snake.swing.frontend.UtilityManager;
import project127.snake.swing.frontend.main.MainFrame;

/**
 * Client application of the project.
 * 
 * @author Valentin Emilov Ivanov
 * @ID 2095483
 * @author Rovshan Ayyubov
 * @ID 2157470
 * 
 */
public class Client {

    public void run() {
        StateProvider state = new StateManager();
        state.setUtilityProvider(new UtilityManager());
        new MainFrame(state);
        state.getSnakeProvider().start();
    }

}
