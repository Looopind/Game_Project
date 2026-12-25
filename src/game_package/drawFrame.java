package game_package;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

public class drawFrame extends JFrame {
    int WIDTH, HEIGHT;
    Canvas Screen;
    BufferedImage buffer;
    Graphics bg;
    Thread gameLoop;

    Player player;

    public drawFrame(int width, int height) {
        WIDTH = width;
        HEIGHT = height;
        gameLoop = new Thread(initLoop());
        player = new Player(new int[] { WIDTH / 2, HEIGHT / 2 });
        initPlayer();

        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        bg = buffer.createGraphics();
        setVisible(true);
        initFrame(getInsets());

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
        // player
        bg.setColor(Color.RED);
        bg.fillRect(player.location[0], player.location[1], 50, 100);
        //System.out.println("player: "+player.location[0]+", "+player.location[1]);
        Screen.repaint();
    }

    public Runnable initLoop() {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                while (true) {
                    player.move();
                    paintObjects();
                    try {
                        gameLoop.sleep(100);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        return task;
    }

    public void initPlayer() {
        addKeyListener(player.getKeySetting());
    }

    public static void main(String[] args) {
        new drawFrame(1000, 650);
    }
}
