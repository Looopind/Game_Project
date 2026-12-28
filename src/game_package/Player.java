package game_package;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import game_package.Platform.Direction;

public class Player {
    int[] location; // x, y -> Point of LeftBottom
    int[] size; // width, height
    int life;
    int stepSize;
    boolean[] isActing; // LEFT, RIGHT, JUMP
    boolean isJumpable;

    public Player() {
        location = new int[] { 0, 0 };
        size = new int[] { 50, 100 };
        life = 0;
        stepSize = 25;
        isActing = new boolean[] { false, false, false };
        isJumpable = true;
    }

    public Player(int[] firstLocation, int[] playerSize) {
        this();
        location = firstLocation;
        size = playerSize;
        stepSize = playerSize[0] / 2;
    }

    public Player(int[] firstLocation) {
        this();
        location = firstLocation;
    }

    public KeyAdapter getKeySetting() {
        KeyAdapter keySet = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A: // LEFT
                        isActing[0] = true;
                        break;
                    case KeyEvent.VK_D: // RIGHT
                        isActing[1] = true;
                        break;
                    case KeyEvent.VK_SPACE: // JUMP
                        if (isJumpable) {
                            isActing[2] = true;
                        }
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A:
                        isActing[0] = false;
                        break;
                    case KeyEvent.VK_D:
                        isActing[1] = false;
                        break;
                    case KeyEvent.VK_SPACE:
                        isActing[2] = false;
                        break;
                }
            }
        };
        return keySet;
    }

    public void move(ArrayList<Platform> platforms) {
        if (isActing[0]) { // isLEFT
            for (Platform p : platforms) {
                if (p.isCollided(Player.this, Direction.LEFT)) {
                    isActing[0] = false;
                    return;
                }
            }
            location[0] -= 25;
        }
        if (isActing[1]) { // isRIGHT
            for (Platform p : platforms) {
                if (p.isCollided(Player.this, Direction.RIGHT)) {
                    isActing[1] = false;
                    return;
                }
            }
            location[0] += 25;
        }
        if (isActing[2] && isJumpable) { // isJump
            jump().start();
        }
    }

    public Thread jump() {
        Thread jumpThread = new Thread(new Runnable() {
            @Override
            public void run() {
                isJumpable = false;
                int vy = 50;
                for (int i = 0; i < 11; i++) {
                    location[1] -= vy;
                    vy -= 10;
                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }
                }
                isJumpable = true;
            }
        });
        return jumpThread;
    }
}
