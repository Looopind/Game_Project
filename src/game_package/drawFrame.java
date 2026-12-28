package game_package;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import javax.swing.JFrame;

public class drawFrame extends JFrame {
    final int tick = 50; // millis
    int WIDTH, HEIGHT;
    Canvas Screen;
    BufferedImage buffer;
    Graphics bg;
    Thread gameLoop;

    Player player;
    ArrayList<Platform> platforms = new ArrayList<>();

    public drawFrame(int width, int height) {
        WIDTH = width;
        HEIGHT = height;

        // Game_Components
        gameLoop = new Thread(initLoop(tick));
        initPlatforms();
        initPlayer();

        // Frame and Canvas
        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        bg = buffer.createGraphics();
        setVisible(true);
        initFrame(getInsets());

        // Start the Game
        gameLoop.start();
        System.out.println("GAME START");
    }

    public void initFrame(Insets insets) {
        // Accurate Size
        setSize(insets.left + WIDTH + insets.right, insets.top + HEIGHT + insets.bottom);
        System.out.println("FRAME_SIZE: " + getWidth() + ", " + getHeight());
        Screen = new Canvas() {
            @Override
            public void paint(Graphics g) {
                g.drawImage(buffer, 0, 0, this);
            }

            @Override
            public void update(Graphics g) {
                paint(g);
            }
        };
        Screen.setBounds(0, 0, WIDTH, HEIGHT);
        Screen.setFocusable(false);
        System.out.println("SCREEN_SIZE: " + Screen.getWidth() + ", " + Screen.getHeight());
        add(Screen);

        // Function
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setTitle("THE GAME: Like SKULL");
    }

    public void paintObjects() {
        // Background
        bg.setColor(Color.GRAY);
        bg.fillRect(0, 0, WIDTH, HEIGHT);

        // Objects
        // platforms
        for (Platform platform : platforms) {
            bg.setColor(Color.GREEN);
            bg.fillRect(platform.location[0], platform.location[1] - platform.size[1], platform.size[0],
                    platform.size[1]);
            bg.setColor(Color.BLACK);
            bg.drawString(platform.label, platform.location[0] + platform.size[0] / 2,
                    platform.location[1] + platform.size[1] / 2);
            bg.fillOval(platform.location[0], platform.location[1], 5, 5);
        }
        // player
        bg.setColor(Color.RED);
        bg.fillRect(player.location[0], player.location[1] - player.size[1], player.size[0], player.size[1]);
        bg.setColor(Color.CYAN);
        bg.fillOval(player.location[0], player.location[1], 5, 5);
        // System.out.println("player: "+player.location[0]+", "+player.location[1]);

        Screen.repaint();
    }

    public Runnable initLoop(int tick) {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                while (true) {
                    player.move(platforms);
                    paintObjects();
                    try {
                        gameLoop.sleep(tick);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        return task;
    }

    public void initPlayer() {
        player = new Player(new int[] { WIDTH / 2, HEIGHT / 2 }, new int[] { 50, 100 });
        addKeyListener(player.getKeySetting());
    }

    public void initPlatforms() {
        Platform platformA = new Platform(new int[] { 100, 300 }, new int[] { 100, 50 }, "A");
        platforms.add(platformA);

        Platform platformB = new Platform(new int[] { 800, 300 }, new int[] { 50, 50 }, "B");
        platforms.add(platformB);
    }

    public static void main(String[] args) {
        new drawFrame(1000, 650);
    }
}
