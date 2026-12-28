package game_package;

import game_package.Platform.Direction;

public class Platform {
    int[] location; // x, y -> Point of LeftBottom
    int[] size; // width, height
    String label;

    public Platform() {
        location = new int[] { 0, 0 };
        size = new int[] { 50, 100 };
        label = null;
    }

    public Platform(int[] firstLocation, int[] platformSize, String label) {
        location = firstLocation;
        size = platformSize;
        this.label = label;
    }

    public boolean isCollided(Player player, Direction dir) { // Left:0, Right:1, Bottom:2, Top:3
        boolean result = false;
        int margin = player.stepSize;

        int testerX = 0;
        int testerY = 0;    
        switch (dir) {

            case Direction.LEFT:
                testerX = player.location[0] - margin;
                break;
            case Direction.RIGHT:
                testerX = player.location[0] + player.size[0] + margin;
                break;
            case Direction.BOTTOM:
                if (player.location[1] - margin < location[1] + size[1]) {
                    System.out.println("BOTTOM");
                    result = true;
                }
                break;
            case Direction.TOP:
                if (player.location[1] + player.size[1] + margin > location[1]) {
                    System.out.println("TOP");
                    result = true;
                }
                break;
            default:
                System.out.println("ERROR: Wrong Input Direction.");
                return false;
        }
        //Need To Develop
        if (testerX > location[0] && testerX < location[0] + size[0]) {
            System.out.println("X");
            result = true;
        }
        return result;
    }

    public enum Direction {
        LEFT,
        RIGHT,
        BOTTOM,
        TOP;
    }
}
