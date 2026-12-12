package comp2450.model;

import com.google.common.base.Preconditions;

public record SpeedPotion(Maze maze, Coordinate position, int durationTurns) implements Item {
    public void applyItem(Player player) {
        checkSpeedPotion();
    }
    public int getX() {
        return position.x;
    }
    public int getY() {
        return position.y;
    }
    private void checkSpeedPotion() {
        Preconditions.checkState(durationTurns >= 1, "Duration of power-up must be greater than or equal to 1.");
    }
}