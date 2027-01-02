package game_package;

import java.util.ArrayList;

public class Lives {
    int[] location;
    int[] size;
    boolean[] LeftRight;    //LEFT, RIGHT
    int life;
    int stepSize;
    boolean isFalling;
    int vy;
    String name;

    public Lives() {
        location = new int[] { 0, 0 };
        size = new int[] { 50, 100 };
        life = 0;
        stepSize = 25;
        isFalling = true;
        LeftRight = new boolean[] {false, false};
        vy = 0;
    }
    
    public void Gravity(ArrayList<Platform> platforms) {
         // Gravity - Need To Fix
        for (Platform p : platforms) {
            if (((p.location[1] - p.size[1] < location[1] + 2) && (p.location[1] > location[1] + 2))
                    && ((location[0] + size[0] > p.location[0]) && (location[0] < p.location[0] + p.size[0]))) {
                isFalling = false;
                vy = 0;
                location[1] = p.location[1] - p.size[1] - 1;
                break;
            }
            isFalling = true;
        }
        if (isFalling) {
            if (vy < 5) {
                vy++;
            } else {
                vy = 5;
            }
            location[1] += vy;
        }
    }

    public void move(ArrayList<Platform> platforms) {
        Gravity(platforms);

        // Walk
        if (LeftRight[0]) { // isLEFT
            for (Platform p : platforms) {
                if (p.isBlocked(this, true)) {
                    LeftRight[0] = false;
                    return;
                }
            }
            location[0] -= stepSize;
        }

        if (LeftRight[1]) { // isRIGHT
            for (Platform p : platforms) {
                if (p.isBlocked(this, false)) {
                    LeftRight[1] = false;
                    return;
                }
            }
            location[0] += stepSize;
        }
    }

    public boolean isBlocked(Lives living, boolean isLeft) {
        int testerX;
        int margin = 5;
        if (isLeft) {
            testerX = living.location[0] - margin;
        } else {
            testerX = living.location[0] + living.size[0] + margin;
        }

        if ((location[1] - size[1] < living.location[1]) && (location[1] > living.location[1] - living.size[1])) {
            if (testerX > location[0] && testerX < location[0] + size[0]) {
                return true;
            }
        }
        return false;
    }


}
