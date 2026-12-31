package game_package;

import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import javax.swing.JFrame;

public class drawFrame extends JFrame {
    final int tick = 50; // millis
    int WIDTH, HEIGHT;
    Canvas Screen;
    BufferedImage buffer;
    Graphics bg;
    Thread gameLoop, paintLoop;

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
        // Frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setTitle("THE GAME: Like SKULL");
        setLayout(null);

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


        Button homeButton = new Button("Home");
        homeButton.setBounds(WIDTH/2, HEIGHT/2, 30, 30);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                System.out.println("Home");
                player.location[0] = WIDTH/2;
                player.location[1] = HEIGHT/2;
            }
        });
        add(homeButton);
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
            bg.drawString(platform.label, platform.location[0], platform.location[1]);
        }
        // player
        bg.setColor(Color.RED);
        bg.fillRect(player.location[0], player.location[1] - player.size[1], player.size[0], player.size[1]);
        // System.out.println("player: "+player.location[0]+", "+player.location[1]);

        Screen.repaint();
    }

    public Runnable initLoop(int tick) {
        Runnable task = new Runnable() {
            public void run() {
                while (true) {
                    player.move(platforms);
                    paintObjects();
                    try {
                        Thread.sleep(tick);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            };
        };
        return task;
    }

    public void initPlayer() {
        player = new Player(new int[] { WIDTH / 2, HEIGHT / 2 }, new int[] { 50, 100 }, 25);
        addKeyListener(player.getKeySetting());
    }

    public void initPlatforms() {
        Platform Ground = new Platform(new int[] { -50, HEIGHT }, new int[] { WIDTH+100, 50 }, "GROUND");
        platforms.add(Ground);

        Platform Frame_Left = new Platform(new int[] { -30, HEIGHT }, new int[] { 30, HEIGHT }, "L");
        platforms.add(Frame_Left);

        Platform Frame_Right = new Platform(new int[] { WIDTH, HEIGHT }, new int[] { 30, HEIGHT }, "R");
        platforms.add(Frame_Right);

        Platform pA = new Platform(new int[] { 50, 550 }, new int[] { 200, 50 }, "pA");
        platforms.add(pA);

        Platform pB = new Platform(new int[] {600, 450}, new int[] {200, 50}, "pB");
        platforms.add(pB);
    }

    public static void main(String[] args) {
        new drawFrame(1000, 650);
    }
}
