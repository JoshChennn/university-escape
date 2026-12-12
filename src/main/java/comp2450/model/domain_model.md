# Domain Model

## Diagram

For the domain model, the Maze class acts as a main game object, holding each of the other instances in it such as walls, guards, assignments, and the player. It stores its own width and height, and ensures that at least one of the required instances exists, and that there is only one exit wall. The walls can be either solid or an exit. The player class contains all of its actions, ensures that it stays within the bounds of the map, and has an inventory for holding assignments and save-for-later power-ups (the SpeedBoost). The open diamonds represent an aggregation, the closed diamonds represent a composition, and the arrowheads represent an implementation. Here is the diagram for my domain model:

```mermaid
classDiagram
    direction TB
    class Maze {
        -int width
        -int height
        -int totalAssignments
        -int completedAssignments
        -ArrayList~Guards~ guards
        -Player player
        -ArrayList~Wall~ walls
        -ArrayList~Assignment~ assignments
        -ArrayList~Item~ items
    }

    class Coordinate {
        -int x
        -int y
    }

    class Guard {
        -Coordinate position
        +move(Coordinate position, Direction direction) void
    }

    class Item {
        -Coordinate position
        +applyItem(Player player)
    }

    class Wall {
        -WallType type
        -Coordinate position
    }

    class WallType {
        WALL
        EXIT
    }

    class InstantExtraLife {
        +applyItem(Player player)
    }

    class InstantExtraPoints {
        -int points
        +applyItem(Player player)
    }

    class Player {
        -Coordinate position
        -int speed
        -int lives
        -ArrayList~SpeedPotion~ inventory
        -ArrayList~Assignment~ assignmentInventory
        -int points
        -boolean boostActive
        -Guard nearestGuard
        +move(Coordinate position, Direction direction) void
        +applyItem(Item items) void
        +doAssignment(Assignment assignment) boolean
        +completeSet(List~Assignment~ assignmentInventory) : void
    }

    class SpeedPotion {
        -int durationTurns
        +applyItem(Player player)
        +increaseSpeed(Player player, speed)
    }

    class KillPotion {
        +applyItem(Player player)
        +removeGuard(Guard guard)
    }

    class Set {
        -String name
        -ArrayList~Assignment~ assignmentsInSet
        -int assignmentsCompleted
    }

    class Assignment {
        -String name
        -Set owner
        -boolean completed
        -Coordinate position
    }

    class Move {
        +move(Coordinate position, Direction direction) void
    }

    class Stack {
        +push(Node node) void
        +pop() Node
        +peek() Node
        +size() int
        +isEmpty() boolean
    }

    class LinkedListStack {
        -Node root
        +push(Node node) void
        +pop() Node
        +peek() Node
        +size() int
        +isEmpty() boolean
    }

    class Node {
        -Coordinate coordinate
        -Node nextNode
    }

    <<Enumeration>> WallType
    <<Interface>> Item
    <<Interface>> Move
    <<Interface>> Stack
    <<Record>> Wall
    <<Record>> InstantExtraLife
    <<Record>> InstantExtraLife

    note for Maze "class invariants:<br>width &gt;= 1<br>height &gt;= 1<br>totalAssignments &gt;= 1<br>completedAssignments &gt;= 0<br>guards.length &gt;= 1<br>player != null<br>walls.length >= 1<br>assignments.length &gt;= 1<br>items.length >= 0"
    note for Wall "class invariants:<br>type == WALL or EXIT<br>position != null"
    note for Player "class invariants:<br>position != null<br>speed >= 1<br>lives &gt;= 0<br>inventory.length >= 0<br> assignmentInventory.length >= 0<br>points >= 0<br>boostActive != null"
    note for Guard "class invariants:<br>position != null"
    note for Set "class invariants:<br>name != null<br>!name.isEmpty()<br>assignmentsInSet != null<br>assignmentsCompleted <= assignmentsInSet.size()<br>assignmentsCompleted >= 0"
    note for Assignment "class invariants:<br>position != null<br>name != null<br>!name.isEmpty()<br>owner != null"
    note for Coordinate "class invariants:<br>x >= 0<br>y >= 0<br>x <= Maze.width<br>y <= Maze.height"
    note for SpeedPotion "class invariants:<br>durationTurns >= 1"
    note for InstantExtraPoints "class invariants:<br>points > 0"
    note for Node "class invariants:<br>coordinate != null"
    note for LinkedListStack "class invariants:<br>root != null"

    Maze --* Wall
    Maze --* Set
    Maze --* Player
    Maze --* Guard
    Maze --* Item
    Wall --* WallType
    Item <-- SpeedPotion
    Item <-- KillPotion
    Item <-- InstantExtraLife
    Item <-- InstantExtraPoints
    Player --* SpeedPotion
    Player --* KillPotion
    Player --* Set
    Player --> Move
    Guard --> Move
    Set --* Assignment
    Player --> Coordinate
    Guard --> Coordinate
    Item --> Coordinate
    Set --> Coordinate
    Wall --> Coordinate
    LinkedListStack --> Stack
    LinkedListStack --* Node
    Maze --* LinkedListStack
```