/**
 * InstantExtraPoints. Gives player points immediately upon collection.
 */

package comp2450.model;

import com.google.common.base.Preconditions;

public record InstantExtraPoints(Maze maze, Coordinate position, int points) implements Item {
    public void applyItem(Player player) {
        player.points = player.points + points;
        checkInstantExtraPoints();
    }
    public int getX() {
        return position.x;
    }
    public int getY() {
        return position.y;
    }
    private void checkInstantExtraPoints() {
        Preconditions.checkNotNull(position, "Position can't be null.");
        Preconditions.checkState(points > 0, "Point value of power-up must be greater than 0.");
    }
}