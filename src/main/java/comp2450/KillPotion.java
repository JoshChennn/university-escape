package comp2450;

public record KillPotion(Maze maze, Coordinate position, Guard guard) implements Item {
    public void applyItem(Player player) {
        removeGuard(guard);
    }
    public void removeGuard(Guard guard) {
        maze.guards.remove(guard);
    }
    public int getX() {
        return position.x;
    }
    public int getY() {
        return position.y;
    }
}