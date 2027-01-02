package game_package;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Player extends Lives {
    boolean Jump;
    boolean isJumpable;
    boolean isJumping;

    public Player() {
        super();
        life = 100;
        Jump = false;
        isJumpable = true;
        isFalling = true;
        name = "Player";
    }

    public Player(int[] firstLocation) {
        this();
        location = firstLocation;
    }

    public Player(int[] firstLocation, int[] playerSize, int stepSize, String NickName) {
        this(firstLocation);
        size = playerSize;
        this.stepSize = stepSize;
        name = NickName;
    }

    public KeyAdapter getKeySetting() {
        KeyAdapter keySet = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A: // LEFT
                        LeftRight[0] = true;
                        break;
                    case KeyEvent.VK_D: // RIGHT
                        LeftRight[1] = true;
                        break;
                    case KeyEvent.VK_SPACE: // JUMP
                        if (isJumpable) {
                            Jump = true;
                        }
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A:
                        LeftRight[0] = false;
                        break;
                    case KeyEvent.VK_D:
                        LeftRight[1] = false;
                        break;
                    case KeyEvent.VK_SPACE:
                        Jump = false;
                        break;
                }
            }
        };
        return keySet;
    }

    @Override
    public void Gravity(ArrayList<Platform> platforms) {
        for (Platform p : platforms) {
            if (((p.location[1] - p.size[1] < location[1] + 2) && (p.location[1] > location[1] + 2))
                    && ((location[0] + size[0] > p.location[0]) && (location[0] < p.location[0] + p.size[0]))) {
                isFalling = false;
                isJumpable = true;
                vy = 0;
                location[1] = p.location[1] - p.size[1] - 1;
                break;
            }
            isFalling = true;
        }
        if (isFalling && !isJumping) {
            isJumpable = false;
            if (vy < 5) {
                vy++;
            } else {
                vy = 5;
            }
            location[1] += vy;
        }
    }

    @Override
    public void move(ArrayList<Platform> platforms) {
        super.move(platforms);

        // Jump
        if (Jump && isJumpable) {
            jump().start();
        }
    }

    public Thread jump() {
        Thread jumpThread = new Thread(new Runnable() {
            @Override
            public void run() {
                isJumpable = false;
                isJumping = true;
                int up = 50;
                for (int i = 0; i < 5; i++) {
                    location[1] -= up;
                    up -= 2;
                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }
                }
                isJumping = false;
            }
        });
        return jumpThread;
    }

}
