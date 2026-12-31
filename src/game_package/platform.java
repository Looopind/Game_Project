package game_package;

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

    public boolean isBlocked(Player player, boolean isLeft) {
        int testerX;
        int margin = 5;
        if (isLeft) {
            testerX = player.location[0] - margin;
        } else {
            testerX = player.location[0] + player.size[0] + margin;
        }

        if ((location[1] - size[1] < player.location[1]) && (location[1] > player.location[1] - player.size[1])) {
            if (testerX > location[0] && testerX < location[0] + size[0]) {
                //System.out.println("Blocked by " + label);
                return true;
            }
        }
        return false;
    }

}
