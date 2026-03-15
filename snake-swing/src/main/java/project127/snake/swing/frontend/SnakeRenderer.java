package project127.snake.swing.frontend;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Shape;
import project127.snake.headless.CoreSnapshot;
import project127.snake.swing.frontend.LookProvider.ColorOf;

/**
 * Rendering of a Snake's core is done by this class.
 */
public class SnakeRenderer {

    private LookProvider look;
    private Graphics graphics;
    private Dimension renderArea;
    private CoreSnapshot view;
    private double tickProgress;
    private int scale;
    private int offsetX;
    private int offsetY;

    /**
     * Initialize object.
     * 
     * @param look         A look provider used by the renderer for colors.
     * @param graphics     Graphics object of the component.
     * @param renderArea   Area in which the rendering will take place.
     * @param view         A snapshot of a Snake's core.
     * @param tickProgress The tick progress of a Snake's game thread.
     */
    public SnakeRenderer(LookProvider look,
            Graphics graphics,
            Dimension renderArea,
            CoreSnapshot view,
            double tickProgress) {
        this.look = look;
        this.graphics = graphics;
        this.renderArea = renderArea;
        this.view = view;
        this.tickProgress = tickProgress;
    }

    /**
     * Render a snake grid, snake and apple to a graphcis object.
     * 
     * @param look         A look provider used by the renderer for colors.
     * @param graphics     Graphics object of the component.
     * @param renderArea   Area in which the rendering will take place.
     * @param view         A snapshot of a Snake's core.
     * @param tickProgress The tick progress of a Snake's game thread.
     */
    public static void render(
            LookProvider look,
            Graphics graphics,
            Dimension renderArea,
            CoreSnapshot view,
            double tickProgress) {
        new SnakeRenderer(look, graphics, renderArea, view, tickProgress).render();
    }

    private void render() {
        this.scale = Math.min(Math.max(this.renderArea.width / view.getWidth(), 1),
                Math.max(this.renderArea.height / view.getHeight(), 1));
        this.offsetX = (this.renderArea.width - applyScale(view.getWidth())) / 2;
        this.offsetY = (this.renderArea.height - applyScale(view.getHeight())) / 2;

        Shape oldClip = graphics.getClip();
        this.setRenderArea();

        this.renderBackground();
        this.renderApple();
        for (int i = view.getFragments() - 1; i >= 0; i -= 1) {
            this.renderFragment(i);
        }
        graphics.setClip(oldClip);
    }

    private void renderFragment(int i) {
        int x = transformX(view.getX()[i]);
        int y = transformY(view.getY()[i]);
        int width = applyScale(1);
        int height = applyScale(1);
        int interpolation = applyScale(1)
                - Math.max((int) ((double) applyScale(1) * tickProgress), 1);
        Color color = Color.BLACK;
        switch (view.getDir()[i]) {
            case DOWN:
                color = this.look.get(ColorOf.SNAKE_FRAGMENT_DOWN);
                y -= interpolation;
                break;
            case LEFT:
                color = this.look.get(ColorOf.SNAKE_FRAGMENT_LEFT);
                x += interpolation;
                break;
            case RIGHT:
                color = this.look.get(ColorOf.SNAKE_FRAGMENT_RIGHT);
                x -= interpolation;
                break;
            case UP:
                color = this.look.get(ColorOf.SNAKE_FRAGMENT_UP);
                y += interpolation;
                break;
            default:
                break;
        }

        graphics.setColor(color);
        fillRectHelper(x, y, width, height);
    }

    private void fillRectHelper(int x, int y, int width, int height) {
        Rectangle clip = graphics.getClip().getBounds();
        graphics.fillRect(x, y, width, height);
        if (!(view.isGameOver() || view.isPaused())) {
            graphics.fillRect(x, y - clip.height, width, height);
            graphics.fillRect(x - clip.width, y, width, height);
            graphics.fillRect(x, y + clip.height, width, height);
            graphics.fillRect(x + clip.width, y, width, height);
        }
    }

    private void setRenderArea() {
        graphics.setClip(
                transformX(0),
                transformY(0),
                applyScale(view.getWidth()),
                applyScale(view.getHeight()));
    }

    private void renderBackground() {
        graphics.setColor(this.look.get(ColorOf.SNAKE_GRID_EVEN));
        for (int i = 0; i < view.getWidth(); i += 2) {
            for (int j = 0; j < view.getHeight(); j += 2) {
                graphics.fillRect(transformX(i), transformY(j), applyScale(1), applyScale(1));
            }
        }
        for (int i = 1; i < view.getWidth(); i += 2) {
            for (int j = 1; j < view.getHeight(); j += 2) {
                graphics.fillRect(transformX(i), transformY(j), applyScale(1), applyScale(1));
            }
        }

        graphics.setColor(this.look.get(ColorOf.SNAKE_GRID_ODD));
        for (int i = 1; i < view.getWidth(); i += 2) {
            for (int j = 0; j < view.getHeight(); j += 2) {
                graphics.fillRect(transformX(i), transformY(j), applyScale(1), applyScale(1));
            }
        }
        for (int i = 0; i < view.getWidth(); i += 2) {
            for (int j = 1; j < view.getHeight(); j += 2) {
                graphics.fillRect(transformX(i), transformY(j), applyScale(1), applyScale(1));
            }
        }

    }

    private void renderApple() {
        graphics.setColor(this.look.get(ColorOf.SNAKE_APPLE));
        graphics.fillRect(
                transformX(view.getAppleX()),
                transformY(view.getAppleY()),
                applyScale(1),
                applyScale(1));
    }

    private int transformX(int unit) {
        return applyOffsetX(applyScale(unit));
    }

    private int transformY(int unit) {
        return applyOffsetY(applyScale(unit));
    }

    private int applyOffsetX(int unit) {
        return unit + offsetX;
    }

    private int applyOffsetY(int unit) {
        return unit + offsetY;
    }

    private int applyScale(int unit) {
        return unit * scale;
    }
}
