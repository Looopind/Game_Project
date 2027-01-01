package game_package;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Player {
    int[] location; // x, y -> Point of LeftBottom
    int[] size; // width, height
    int life;
    int stepSize;
    boolean[] isActing; // LEFT, RIGHT, JUMP
    boolean isJumpable;
    boolean isFalling;
    boolean isJumping;
    int vy;

    public Player() {
        location = new int[] { 0, 0 };
        size = new int[] { 50, 100 };
        life = 0;
        stepSize = 25;
        isActing = new boolean[] { false, false, false };
        isJumpable = true;
        isFalling = true;
        vy = 0;
    }

    public Player(int[] firstLocation, int[] playerSize, int stepSize) {
        this();
        location = firstLocation;
        size = playerSize;
        this.stepSize = stepSize;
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
        // Gravity - Need To Fix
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

        // Walk
        if (isActing[0]) { // isLEFT
            for (Platform p : platforms) {
                if (p.isBlocked(this, true)) {
                    isActing[0] = false;
                    return;
                }
            }
            location[0] -= stepSize;
        }

        if (isActing[1]) { // isRIGHT
            for (Platform p : platforms) {
                if (p.isBlocked(this, false)) {
                    isActing[1] = false;
                    return;
                }
            }
            location[0] += stepSize;
        }

        // Jump
        if (isActing[2] && isJumpable) { // isJump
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
