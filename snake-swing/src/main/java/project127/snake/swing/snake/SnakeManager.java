package project127.snake.swing.snake;

import javax.swing.SwingWorker;
import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.frontend.Reactive;

/**
 * The snake manager classes manages the state of the Snake game's core and
 * since the class implements SnakeProvider, it can be accessed throughout
 * StatefulPanels.
 */
public class SnakeManager implements SnakeProvider {

    private Reactive reactive;
    private SnakeThread snakeThread;
    private boolean started = false;

    public SnakeManager(Reactive reactive) {
        this.reactive = reactive;
    }

    @Override
    public void start() {
        if (started) {
            System.err.println("STARTED??");
            return;
        }
        this.snakeThread = new SnakeThread(reactive);
        (new SwingWorker<Integer, Integer>() {
            @Override
            protected Integer doInBackground() throws Exception {
                snakeThread.start();
                snakeThread.join();
                return 0;
            }
        }).execute();
        this.started = true;
    }

    @Override
    public void switchLevel(Level level) {
        this.snakeThread.switchLevel(level);
    }

    @Override
    public CoreSnapshot getCoreSnapshot() {
        return this.snakeThread.getCoreSnapshot();
    }

    @Override
    public Level getLevel() {
        return this.snakeThread.getLevel();
    }

    @Override
    public Integer getHighscore(Level level) {
        return this.snakeThread.getHighscore(level);
    }

    @Override
    public Integer getHighscore() {
        return this.snakeThread.getHighscore(this.getLevel());
    }

}
