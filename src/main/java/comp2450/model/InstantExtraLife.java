/**
 * InstantExtraLife. The first type of instant use power-up the player can collect, which gives an extra life.
 */

package comp2450.model;

public record InstantExtraLife(Maze maze, Coordinate position) implements Item {
    public void applyItem(Player player) {

    }
    public int getX() {
        return position.x;
    }
    public int getY() {
        return position.y;
    }
}