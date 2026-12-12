/**
 * The main coordinate system that tracks positions, each game object has a Coordinate object.
 */

package comp2450.model;
import com.google.common.base.Preconditions;

public class Coordinate {
    Maze maze;
    int x;
    int y;

    Coordinate(Maze maze, int x, int y) {
        this.maze = maze;
        this.x = x;
        this.y = y;
    }
    Coordinate(Maze maze) {
        this.maze = maze;
        maze.coords = new String[maze.width][maze.height];
        for (int i = 0; i < maze.width; i++) {
            for (int j = 0; j < maze.height; j++) {
                maze.coords[i][j] = "□ ";
            }
        }
        checkCoordinate();
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

    private void checkCoordinate() {
        Preconditions.checkState(x >= 0, "X must be greater than 0.");
        Preconditions.checkState(y >= 0, "Y must be greater than 0.");
        Preconditions.checkState(x <= maze.width, "X must be less than the width of the maze.");
        Preconditions.checkState(y <= maze.height, "Y must be less than the height of the maze.");
    }
}