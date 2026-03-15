package project127.input;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

/**
 * Default implementation for InputManager, meant to be fed with keyboard input
 * from an external application.
 */
public class InputManager {
    private final int capacity;
    private Semaphore semaphore;
    private ArrayList<InputState> keyQueue;

    /**
     * Initialize InputManager with a given capacity, making sure not to allow too
     * many inputs in at the same time.
     * 
     * @param capacity Capacity of the internal key queue.
     */
    public InputManager(int capacity) {
        this.capacity = capacity;
        this.semaphore = new Semaphore(1);
        this.keyQueue = new ArrayList<InputState>();
    }

    /**
     * Get first InputState from the internal input queue.
     * 
     * @return InputState from the internal input queue.
     */
    public InputState consume() {
        InputState key = InputState.NONE;
        this.semaphore.acquireUninterruptibly();
        if (this.keyQueue.size() == 0) {
            this.semaphore.release();
            return key;
        }
        key = this.keyQueue.removeFirst();
        this.semaphore.release();
        return key;
    }

    /**
     * Add input to the internal input queue.
     * 
     * @param key Key to be added.
     */
    public void add(InputState key) {
        if (key == null) {
            return;
        }
        this.semaphore.acquireUninterruptibly();
        if (this.keyQueue.size() < this.capacity) {
            this.keyQueue.add(key);
        }
        this.semaphore.release();
    }

    /**
     * Clear all inputs from the internal input queue.
     */
    public void clear() {
        this.semaphore.acquireUninterruptibly();
        this.keyQueue.clear();
        this.semaphore.release();
    }
}