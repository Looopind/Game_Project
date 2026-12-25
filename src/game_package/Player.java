package game_package;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Player {
    static int[] location;
    int life;
    static boolean[] action; // LEFT, RIGHT, JUMP

    public Player() {
        location = new int[] { 0, 0 };
        life = 0;
        action = new boolean[] { false, false, false };
    }

    public Player(int[] firstLocation) {
        this();
        location = firstLocation;
    }

    public static KeyAdapter getKeySetting() {
        KeyAdapter keySet = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A:
                        action[0] = true;
                        break;
                    case KeyEvent.VK_D:
                        action[1] = true;
                        break;
                    case KeyEvent.VK_SPACE:
                        action[2] = true;
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A:
                        action[0] = false;
                        break;
                    case KeyEvent.VK_D:
                        action[1] = false;
                        break;
                    case KeyEvent.VK_SPACE:
                        action[2] = false;
                        break;
                }
            }
        };
        return keySet;
    }

    public static void move() {
        if (action[0]) { // isLEFT
            location[0] -= 25;
        }
        if (action[1]) { // isRIGHT
            location[0] += 25;
        }
        if(action[2]) { // isJump
            jump();
        }

    }

    public static void jump() {
        
    }
}
