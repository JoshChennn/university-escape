/**
 * The maze. ALl maze properties are stored here like a main game object.
 */

package comp2450.model;

import com.google.common.base.Preconditions;

import java.util.ArrayList;

public class Maze {
    //public static ArrayList<Coordinate> coords = new ArrayList<>();
    public ArrayList<Item> items = new ArrayList<>();
    public ArrayList<Set> sets = new ArrayList<>();
    public ArrayList<Assignment> assignments = new ArrayList<>();
    public String[][] coords;
    public boolean playerAdded = false;
    public ArrayList<Guard> guards = new ArrayList<>();
    public Coordinate coordinate;

    public int width;
    public int height;
    int totalAssignments;
    int completedAssignments;
    Player player = new Player(this, 0, 0);
    ArrayList<Wall> walls;
    Maze(int width, int height) {
        this.width = width;
        this.height = height;
        this.coordinate = new Coordinate(this);
        checkMaze();
    }

    private void checkMaze() {
        // Class invariants
        Preconditions.checkState(width >= 0, "Maze width can't be negative.");
        Preconditions.checkState(height >= 0, "Maze height can't be negative.");
        Preconditions.checkState(totalAssignments >= 0, "Total number of assignments can't be negative.");
        Preconditions.checkState(completedAssignments >= 0, "Number of completed assignments can't be negative.");
        Preconditions.checkNotNull(player, "Maze must have a player, can't be null.");
//        Preconditions.checkNotNull(walls, "Maze must have walls, can't be null.");
//        Preconditions.checkNotNull(assignments, "Maze must have assignments, can't be null.");
//        Preconditions.checkNotNull(items, "Maze must have items, can't be null.");
    }
}