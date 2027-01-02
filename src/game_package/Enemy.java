package game_package;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;

public class Enemy extends Lives {
    Random random;
    Timer decideTimer;
    int[] actions;
    Player player;

    public Enemy(Player player) {
        super();
        random = new Random();
        actions = new int[] {0, 1, 2, 2, 2};    //frequency
        this.player = player;
        decideTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                decide();
            }
        });

        //start
        decideTimer.start();
    }

    public Enemy(int[] firstLocation, int[] enemySize, int stepSize, Player player) {
        this(player);
        location = firstLocation;
        size = enemySize;
        this.stepSize = stepSize;
    }

    public void decide() {
        switch (actions[random.nextInt(actions.length)]) {
            case 0: // LEFT
                LeftRight[0] = true;
                LeftRight[1] = false;
                break;
            case 1: // RIGHT
                LeftRight[0] = false;
                LeftRight[1] = true;
                break;
            case 2: // STAY
                LeftRight[0] = false;
                LeftRight[1] = false;
                break;
        }
    }

    @Override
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

            if(isBlocked(player, true)) {
                System.out.println("Left ATTACK "+player.name);
                attack(player);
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

            if(isBlocked(player, false)) {
                System.out.println("Right ATTACK "+player.name);
                attack(player);
            }
            location[0] += stepSize;
        }
    }

    public void attack(Player player) {
        LeftRight[0] = false;
        LeftRight[1] = false;
        player.life--;
        System.out.println("LIFE: "+player.life);
    }

}
