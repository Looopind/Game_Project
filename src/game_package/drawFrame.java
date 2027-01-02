package game_package;

import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.Timer;

public class drawFrame extends JFrame {
    final int tick = 50; // millis
    int WIDTH, HEIGHT;
    Canvas Screen;
    BufferedImage buffer;
    Graphics bg;
    Timer paintLoop;
    Thread gameLoop;

    Player player;
    ArrayList<Platform> platforms = new ArrayList<>();
    ArrayList<Enemy> enemies = new ArrayList<>();

    BufferedImage BackgroundImg;

    public drawFrame(int width, int height) {
        WIDTH = width;
        HEIGHT = height;

        // Game_Components
        gameLoop = new Thread(initGameLoop());
        paintLoop = new Timer(tick, initPaintLoop());
        initPlatforms();
        initPlayer();
        initEnemies();

        // Frame and Canvas
        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        bg = buffer.createGraphics();
        setVisible(true);
        initFrame(getInsets(), Toolkit.getDefaultToolkit().getScreenSize());
        try {
            BackgroundImg = ImageIO.read(new File("resources/img/Background.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start the Game
        gameLoop.start();
        paintLoop.start();
        System.out.println("GAME START");
    }

    public void initFrame(Insets insets, Dimension WindowSize) {
        // Frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setTitle("THE GAME: Like SKULL");
        setLayout(null);

        // Accurate Size
        setSize(insets.left + WIDTH + insets.right, insets.top + HEIGHT + insets.bottom);
        setLocation((WindowSize.width - getWidth()) / 2, (WindowSize.height - getHeight()) / 2);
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

        Button homeButton = new Button("Home");
        homeButton.setBounds(WIDTH / 2, HEIGHT / 2, 30, 30);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                System.out.println("Home");
                player.location[0] = WIDTH / 2;
                player.location[1] = HEIGHT / 2;
            }
        });
        add(homeButton);
    }

    public void paintObjects() {
        // Background
        bg.drawImage(BackgroundImg, 0, 0, Screen);

        // Objects
        // platforms
        for (Platform platform : platforms) {
            bg.setColor(Color.GREEN);
            bg.fillRect(platform.location[0], platform.location[1] - platform.size[1], platform.size[0],
                    platform.size[1]);
            bg.setColor(Color.BLACK);
            bg.drawString(platform.label, platform.location[0], platform.location[1]);
        }

        // Enemies
        for (Enemy enemy : enemies) {
            bg.setColor(Color.RED);
            bg.fillRect(enemy.location[0], enemy.location[1] - enemy.size[1], enemy.size[0], enemy.size[1]);
        }

        // player
        bg.setColor(Color.BLUE);
        bg.fillRect(player.location[0], player.location[1] - player.size[1], player.size[0], player.size[1]);
        // System.out.println("player: "+player.location[0]+", "+player.location[1]);

        Screen.repaint();
    }

    public Runnable initGameLoop() {
        Runnable task = new Runnable() {
            public void run() {
                while (true) {
                    player.move(platforms);
                    for(Enemy enemy : enemies) {
                        enemy.move(platforms);
                    }

                    try {
                        gameLoop.sleep(10);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            };
        };
        return task;
    }

    public ActionListener initPaintLoop() {
        ActionListener task = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paintObjects();
            }
        };
        return task;
    }

    public void initPlayer() {
        player = new Player(new int[] { WIDTH / 2, HEIGHT / 2 }, new int[] { 50, 100 }, 5, "TestPlayer");
        addKeyListener(player.getKeySetting());
    }

    public void initPlatforms() {
        Platform Ground = new Platform(new int[] { -50, HEIGHT }, new int[] { WIDTH + 100, 25 }, "GROUND");
        platforms.add(Ground);

        Platform Frame_Left = new Platform(new int[] { -30, HEIGHT }, new int[] { 30, HEIGHT }, "L");
        platforms.add(Frame_Left);

        Platform Frame_Right = new Platform(new int[] { WIDTH, HEIGHT }, new int[] { 30, HEIGHT }, "R");
        platforms.add(Frame_Right);

        Platform pA = new Platform(new int[] { 50, 400 }, new int[] { 200, 50 }, "pA");
        platforms.add(pA);

        Platform pB = new Platform(new int[] { 600, 450 }, new int[] { 200, 50 }, "pB");
        platforms.add(pB);

        Platform pC = new Platform(new int[] { 100, 150 }, new int[] { 200, 50 }, "pC");
        platforms.add(pC);
    }

    public void initEnemies() {
        Enemy enemy0 = new Enemy(new int[] { WIDTH / 2, HEIGHT / 2 }, new int[] {50, 100}, 5, player);
        enemies.add(enemy0);
    }

    public static void main(String[] args) {
        new drawFrame(960, 540);
    }
}
