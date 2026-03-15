package project127.snake.headless;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 * The core functionality of the Snake game.
 */
public class Core {
    private InputProvider input;
    private Random rng;
    private Semaphore semaphore;

    private int tickrate;
    private int ticks;
    private int width;
    private int height;
    private int fragments;
    private boolean moveThroughWalls;
    private boolean moveThroughFragments;
    private int initialFragments;
    private int[] x;
    private int[] y;
    private FragmentDirection[] dir;
    private int appleX;
    private int appleY;
    private boolean gameOver;
    private boolean paused;

    /**
     * Initialize the game's core with an external input provider.
     * 
     * @param input Input provider.
     */
    public Core(InputProvider input) {
        this.input = input;
        this.rng = new Random();
        this.semaphore = new Semaphore(1);
        this.newGame(5, 6, 6, false, false, 3);
    }

    /**
     * Initialize the core with a new game.
     * 
     * @param tickrate             Tickrate.
     * @param width                Width of the grid.
     * @param height               Height of the grid.
     * @param moveThroughWalls     Ability to move through walls.
     * @param moveThroughFragments Ability to move through fragments.
     * @param initialFragments     Initial number of fragments.
     * @return Snapshot of the core's state.
     */
    public CoreSnapshot newGame(
            int tickrate,
            int width,
            int height,
            boolean moveThroughWalls,
            boolean moveThroughFragments,
            int initialFragments) {
        this.semaphore.acquireUninterruptibly();
        this.tickrate = tickrate;
        this.ticks = 0;
        this.width = width;
        this.height = height;
        this.fragments = initialFragments;
        this.moveThroughWalls = moveThroughWalls;
        this.moveThroughFragments = moveThroughFragments;
        this.initialFragments = initialFragments;
        this.x = new int[this.width * this.height + 1];
        for (int i = 0; i < this.x.length; i += 1) {
            this.x[i] = this.width / 2;
        }
        this.y = new int[this.width * this.height + 1];
        for (int i = 0; i < this.y.length; i += 1) {
            this.y[i] = this.height / 2;
        }
        this.dir = new FragmentDirection[this.width * this.height + 1];
        for (int i = 0; i < this.dir.length; i += 1) {
            this.dir[i] = FragmentDirection.RIGHT;
        }
        this.gameOver = false;
        this.paused = true;
        this.spawnApple();
        CoreSnapshot snapshot = this.createSnapshotInternal();
        this.semaphore.release();
        return snapshot;
    }

    /**
     * Restart the core with its initial parameters.
     * 
     * @return Snapshot of the core's state.
     */
    public CoreSnapshot restartGame() {
        return this.newGame(
                this.tickrate,
                this.width,
                this.height,
                this.moveThroughWalls,
                this.moveThroughFragments,
                this.initialFragments);
    }

    /**
     * Unpause the core.
     * 
     * @return Snapshot of the core's state.
     */
    public CoreSnapshot pause() {
        this.semaphore.acquireUninterruptibly();
        this.paused = true;
        CoreSnapshot snapshot = this.createSnapshotInternal();
        this.semaphore.release();
        return snapshot;
    }

    /**
     * Pause the core.
     * 
     * @return Snapshot of the core's state.
     */
    public CoreSnapshot unpause() {
        this.semaphore.acquireUninterruptibly();
        this.paused = false;
        this.input.clear();
        CoreSnapshot snapshot = this.createSnapshotInternal();
        this.semaphore.release();
        return snapshot;
    }

    private CoreSnapshot createSnapshotInternal() {
        CoreSnapshot snapshot = new CoreSnapshot(
                this.tickrate,
                this.ticks,
                this.width,
                this.height,
                this.fragments,
                this.moveThroughWalls,
                this.moveThroughFragments,
                this.initialFragments,
                this.x,
                this.y,
                this.dir,
                this.appleX,
                this.appleY,
                this.gameOver,
                this.paused);
        return snapshot;
    }

    /**
     * Get a snapshot of the core's state.
     * 
     * @return Snapshot of the core's state.
     */
    public CoreSnapshot createSnapshot() {
        this.semaphore.acquireUninterruptibly();
        CoreSnapshot snapshot = createSnapshotInternal();
        this.semaphore.release();
        return snapshot;
    }

    /**
     * Execute a "step" in the game's logic, doing movement, eating food, checking
     * for collisions.
     * 
     * @return A snapshot of the core's state.
     */
    public CoreSnapshot tick() {
        this.semaphore.acquireUninterruptibly();
        if (this.fragments == this.width * this.height) {
            this.gameOver = true;
        }

        if (this.gameOver || this.paused) {
            CoreSnapshot snapshot = createSnapshotInternal();
            this.semaphore.release();
            return snapshot;
        }

        this.move();
        this.eatApple();
        this.checkCollision();
        this.ticks += 1;
        CoreSnapshot snapshot = createSnapshotInternal();
        this.semaphore.release();
        return snapshot;
    }

    private void move() {
        for (int i = this.fragments; i > 0; i -= 1) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
            dir[i] = dir[i - 1];
        }

        // Consume inputs until the direction of the snake changes to avoid "locking"
        // the snake in a direction in case the input has a lot of the "same" inputs in
        // one direction.
        FragmentDirection initialDir = dir[0];
        do {
            FragmentDirection directionInput = this.input.consume();
            if (directionInput == FragmentDirection.NONE) {
                break;
            }
            dir[0] = switch (directionInput) {
                case DOWN -> dir[1] == FragmentDirection.UP ? dir[1] : FragmentDirection.DOWN;
                case LEFT -> dir[1] == FragmentDirection.RIGHT ? dir[1] : FragmentDirection.LEFT;
                case RIGHT -> dir[1] == FragmentDirection.LEFT ? dir[1] : FragmentDirection.RIGHT;
                case UP -> dir[1] == FragmentDirection.DOWN ? dir[1] : FragmentDirection.UP;
                default -> dir[0];
            };
        } while (initialDir == dir[0]);

        switch (dir[0]) {
            case DOWN:
                moveFragment(this.y, 1, this.height, 0);
                break;
            case LEFT:
                moveFragment(this.x, -1, -1, this.width - 1);
                break;
            case RIGHT:
                moveFragment(this.x, 1, this.width, 0);
                break;
            case UP:
                moveFragment(this.y, -1, -1, this.height - 1);
                break;
            default:
                break;
        }
    }

    private void eatApple() {
        if ((x[0] == appleX) && (y[0] == appleY)) {
            fragments += 1;
            dir[fragments] = dir[fragments - 1];
            spawnApple();
        }
    }

    private void checkCollision() {
        if (!this.moveThroughFragments) {
            for (int i = fragments; i > 0; i -= 1) {
                if ((x[0] == x[i]) && (y[0] == y[i])) {
                    this.gameOver = true;
                }
            }
        }

        if (x[0] < 0 || x[0] >= this.width || y[0] < 0 || y[0] >= this.height) {
            this.gameOver = true;
        }
    }

    private void moveFragment(int[] fragment, int distance, int bounds, int safeSpot) {
        fragment[0] = fragment[0] + distance;
        if (this.moveThroughWalls) {
            if (fragment[0] == bounds) {
                fragment[0] = safeSpot;
            }
        }
    }

    private void spawnApple() {
        if (this.fragments == this.width * this.height) {
            return;
        }

        this.appleX = rng.nextInt(this.width);
        this.appleY = rng.nextInt(this.height);

        while (isAppleOnFragment()) {
            this.appleX = (appleX + 1) % this.width;
            this.appleY = ((appleX == 0) ? ((appleY + 1) % this.height) : (appleY));
        }
    }

    private boolean isAppleOnFragment() {
        for (int i = this.fragments; i >= 0; i -= 1) {
            if ((this.x[i] == this.appleX) && (this.y[i] == this.appleY)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Getters.
     */

    public int getTickrate() {
        return tickrate;
    }

    public int getTicks() {
        return ticks;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getFragments() {
        return fragments;
    }

    public boolean isMoveThroughWalls() {
        return moveThroughWalls;
    }

    public boolean isMoveThroughFragments() {
        return moveThroughFragments;
    }

    public int getInitialFragments() {
        return initialFragments;
    }

    public int[] getX() {
        return x;
    }

    public int[] getY() {
        return y;
    }

    public FragmentDirection[] getDir() {
        return dir;
    }

    public int getAppleX() {
        return appleX;
    }

    public int getAppleY() {
        return appleY;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPaused() {
        return paused;
    }
}
