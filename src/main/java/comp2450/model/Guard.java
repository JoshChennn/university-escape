/**
 * The guard. Main enemy in the game.
 */

package comp2450.model;

public class Guard {
    Maze maze;
    Coordinate position;
    Guard(Maze maze, int x, int y) {
        position = new Coordinate(maze);
        this.position.x = x;
        this.position.y = y;
        this.maze = maze;
    }
}