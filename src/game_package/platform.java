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

    public boolean isCollided(Player player) {
        boolean Collided = false;
        Player tester = new Player(
                new int[] { player.location[0] - player.stepSize, player.location[1] + player.stepSize }, player.size);

        if (tester.location[0] < location[0] + size[0] && tester.location[0] + tester.size[0] > location[0]) { // x
            if (tester.location[1] < location[1] + size[1] && tester.location[1] + tester.size[1] > location[1]) { // y
                System.out.println("Collided with" + label);
                Collided = true;
            }
        }
        return Collided;
    }
}
