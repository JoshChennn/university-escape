package comp2450.model;

public interface Move {
//    +moveUp(position, speed) newXCoordinate
//    +moveDown(position, speed) newXCoordinate
//    +moveLeft(position, speed) newYCoordinate
//    +moveRight(position, speed) newYCoordinate
    public void move(Coordinate position, Direction direction);
}
