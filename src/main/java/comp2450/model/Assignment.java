/**
 * Assignment. A collectable object scattered throughout the maze that the player must pick up. They gain points for completing sets and must finish 50% to win.
 */

package comp2450.model;
import com.google.common.base.Preconditions;

public class Assignment {
    Maze maze;
    Set owner;
    String name;
    boolean completed;
    Coordinate position;
    Assignment(Maze maze, int x, int y, Set owner, String name) {
        this.owner = owner;
        this.name = name;
        position = new Coordinate(maze);
        this.position.x = x;
        this.position.y = y;
        checkAssignment();
    }

    private void checkAssignment() {
        Preconditions.checkNotNull(name, "Name can't be null.");
        Preconditions.checkState(!name.isEmpty(), "Name must have a length greater than 0.");
        Preconditions.checkNotNull(owner, "Owner can't be null.");
    }
}
