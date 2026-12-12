package comp2450.model;

import com.google.common.base.Preconditions;

import java.util.ArrayList;

public class Set {
    Maze maze;
    String name;
    ArrayList<Assignment> assignmentsInSet = new ArrayList<>();
    int assignmentsCompleted = 0;
    Set(Maze maze, String name) {
        this.maze = maze;
        this.name = name;
        checkSet();
    }

    private void checkSet() {
        Preconditions.checkNotNull(name, "Name can't be null.");
        Preconditions.checkState(!name.isEmpty(), "Name must have a length greater than 0.");
        Preconditions.checkNotNull(assignmentsInSet, "Name can't be null.");
        Preconditions.checkState(assignmentsCompleted <= assignmentsInSet.size(), "Number of assignments competed must be less than total number of assignments.");
        Preconditions.checkState(assignmentsCompleted >= 0, "Number of assignments completed can't be negative.");
    }
}