package project127.snake.swing.frontend;

import java.awt.Color;
import java.util.HashMap;
import project127.snake.swing.frontend.LookProvider.ColorOf;
import project127.snake.swing.frontend.LookProvider.Look;

/**
 * The configuration for JComponent's colors in the application.
 */
public class LookConfig {
    public static final HashMap<Look, HashMap<ColorOf, Color>> CONFIG = new HashMap<>() {
        {
            put(Look.CLASSIC, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, Color.WHITE);
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x012F12));

                    put(ColorOf.LABEL_FOREGROUND, Color.WHITE);

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x003915));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x307C0B));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0xAFE794));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0x88D464));

                    put(ColorOf.SNAKE_FRAGMENT_UP, Color.BLACK);
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, Color.BLACK);
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, Color.DARK_GRAY);
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, Color.DARK_GRAY);
                    put(ColorOf.SNAKE_APPLE, Color.RED);

                }
            });
            put(Look.VOLCANO, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, Color.WHITE);
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x611618));

                    put(ColorOf.LABEL_FOREGROUND, Color.WHITE);

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x020000));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x0D0000));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0x3A0809));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0x611618));

                    put(ColorOf.SNAKE_FRAGMENT_UP, new Color(0x307C0B));
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, new Color(0x307C0B));
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, new Color(0x499C21));
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, new Color(0x499C21));
                    put(ColorOf.SNAKE_APPLE, Color.WHITE);

                }
            });
            put(Look.GALAXY, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, new Color(0x9AA345));
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x20062F));

                    put(ColorOf.LABEL_FOREGROUND, new Color(0x9AA345));

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x351149));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x5D1A82));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0xA479AF));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0xC79FD1));

                    put(ColorOf.SNAKE_FRAGMENT_UP, Color.BLACK);
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, Color.BLACK);
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, Color.DARK_GRAY);
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, Color.DARK_GRAY);
                    put(ColorOf.SNAKE_APPLE, Color.RED);

                }
            });
            put(Look.OCEAN, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, Color.WHITE);
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x0B0336));

                    put(ColorOf.LABEL_FOREGROUND, Color.WHITE);

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x0B0336));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x183AB6));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0x7BC6D7));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0xAFE1ED));

                    put(ColorOf.SNAKE_FRAGMENT_UP, new Color(0x0B0336));
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, new Color(0x0B0336));
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, new Color(0x0B0336));
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, new Color(0x0B0336));
                    put(ColorOf.SNAKE_APPLE, Color.RED);

                }
            });
            put(Look.MOUNTAIN, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, Color.WHITE);
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x411300));

                    put(ColorOf.LABEL_FOREGROUND, Color.WHITE);

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x561800));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x88462C));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0x6CDAAB));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0x54AD87));

                    put(ColorOf.SNAKE_FRAGMENT_UP, new Color(0x562700));
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, new Color(0x562700));
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, new Color(0x411E00));
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, new Color(0x411E00));
                    put(ColorOf.SNAKE_APPLE, Color.RED);

                }
            });
            put(Look.SKY, new HashMap<>() {
                {
                    put(ColorOf.BUTTON_FOREGROUND, Color.WHITE);
                    put(ColorOf.BUTTON_BACKGROUND, new Color(0x00372B));

                    put(ColorOf.LABEL_FOREGROUND, Color.WHITE);

                    put(ColorOf.TOPBAR_BACKGROUND, new Color(0x0E5243));
                    put(ColorOf.CONTENT_BACKGROUND, new Color(0x256E5E));

                    put(ColorOf.SNAKE_GRID_EVEN, new Color(0x7BB992));
                    put(ColorOf.SNAKE_GRID_ODD, new Color(0x4D9A6A));

                    put(ColorOf.SNAKE_FRAGMENT_UP, new Color(0x022636));
                    put(ColorOf.SNAKE_FRAGMENT_DOWN, new Color(0x022636));
                    put(ColorOf.SNAKE_FRAGMENT_RIGHT, new Color(0x103D50));
                    put(ColorOf.SNAKE_FRAGMENT_LEFT, new Color(0x103D50));
                    put(ColorOf.SNAKE_APPLE, Color.RED);

                }
            });
        }
    };
}
