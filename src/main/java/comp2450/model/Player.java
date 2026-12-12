package comp2450.model;

import com.google.common.base.Preconditions;

import java.util.ArrayList;

public class Player implements Move {
    Maze maze;
    int speed = 1;
    int lives = 3;
    ArrayList<Item> inventory = new ArrayList<>();
    ArrayList<Assignment> assignmentInventory = new ArrayList<>();
    int points = 0;
    boolean boostActive;
    Guard nearestGuard;
    Coordinate position;

    Player(Maze maze, int x, int y) {
        position = new Coordinate(maze, x, y);
        this.maze = maze;
        checkPlayer();
    }

    public void move(Direction direction) {
        // Move implementation
        checkPlayer();
    }
    public void applyItem(Item item) {
        checkPlayer();
    }
    public boolean doAssignment(Assignment assignment) {
        checkPlayer();
        return false;
    }
    public void completeSet(ArrayList<Assignment> assignmentInventory) {
        points = points + 10;
        checkPlayer();
    }
    public void move(Coordinate coordinate, Direction direction) {
        checkPlayer();
    }

    private void checkPlayer() {
        // Class invariants
        Preconditions.checkState(speed >= 1, "Speed must be greater than or equal to one.");
        Preconditions.checkState(lives >= 0, "Number of lives can't be negative.");
        Preconditions.checkState(inventory.size() >= 0, "Inventory size can't be negative.");
        Preconditions.checkState(assignmentInventory.size() >= 0, "Assignment inventory size can't be negative.");
        Preconditions.checkState(points >= 0, "Points can't be negative.");
        Preconditions.checkNotNull(boostActive, "boostActive can't be null.");
    }
}