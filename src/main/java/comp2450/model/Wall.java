package comp2450.model;

import com.google.common.base.Preconditions;

public record Wall(Maze maze, Coordinate position, WallType wallType) {
    public Wall(Maze maze, Coordinate position, WallType wallType) {
        this.position = position;
        this.wallType = wallType;
        this.maze = maze;
        checkWall();
    }
    private void checkWall() {
        // Class invariants
        Preconditions.checkNotNull(position, "Wall must have a position, can't be null.");
        Preconditions.checkNotNull(wallType, "Wall must have a type, can't be null.");
    }
}