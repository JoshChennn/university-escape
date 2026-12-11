package comp2450;

public record InstantExtraLife(Maze maze, Coordinate position) implements Item {
    public void applyItem(Player player) {

    }
    public int getX() {
        return position.x;
    }
    public int getY() {
        return position.y;
    }
}