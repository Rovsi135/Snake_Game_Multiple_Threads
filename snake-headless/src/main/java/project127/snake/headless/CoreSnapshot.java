package project127.snake.headless;

/**
 * A snapshot of a Snake core's state.
 */
public class CoreSnapshot {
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
     * Create a new core snapshot.
     * 
     * @param tickrate             Tickrate.
     * @param ticks                Ticks elapsed.
     * @param width                Width of the grid.
     * @param height               Height of the grid.
     * @param fragments            Number of fragments.
     * @param moveThroughWalls     Ability to move through walls.
     * @param moveThroughFragments Ability to move through fragments.
     * @param initialFragments     Number of initial fragments.
     * @param x                    X-coordinates of snake fragments.
     * @param y                    Y-coordinates of snake fragments.
     * @param dir                  Directions of snake fragments.
     * @param appleX               X-coordinate of apple.
     * @param appleY               Y-coordnate of apple.
     * @param gameOver             Whether the core is over.
     * @param paused               Whether the core is paused.
     */
    public CoreSnapshot(
            int tickrate,
            int ticks,
            int width,
            int height,
            int fragments,
            boolean moveThroughWalls,
            boolean moveThroughFragments,
            int initialFragments,
            int[] x,
            int[] y,
            FragmentDirection[] dir,
            int appleX,
            int appleY,
            boolean gameOver,
            boolean paused) {
        this.tickrate = tickrate;
        this.ticks = ticks;
        this.width = width;
        this.height = height;
        this.fragments = fragments;
        this.moveThroughWalls = moveThroughWalls;
        this.moveThroughFragments = moveThroughFragments;
        this.initialFragments = initialFragments;
        this.x = new int[x.length];
        this.y = new int[y.length];
        this.dir = new FragmentDirection[dir.length];
        System.arraycopy(x, 0, this.x, 0, x.length);
        System.arraycopy(y, 0, this.y, 0, y.length);
        System.arraycopy(dir, 0, this.dir, 0, dir.length);
        this.appleX = appleX;
        this.appleY = appleY;
        this.gameOver = gameOver;
        this.paused = paused;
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
