# Flows of interaction

## Diagrams

### Main menu

```mermaid
flowchart TB
    subgraph Main menu
        menu[[Select a menu option]]
        selection{Check for valid selection}
        quit[[Exit game]]
        select-level[Select a level]
        game[[Game page]]
        menu ==input: selection==> selection
        selection -.Not a valid selection.-> menu
        selection -.q: Quit.-> quit
        selection -.p: Play.-> select-level
        select-level ==input: level==> game
    end
```

### Player's turn

```mermaid
flowchart TB
    subgraph Player's turn
        select-an-action[[Select an action]]
        selection-turn{Check for valid selection}
        move-option[[Move option menu]]
        powerup-option[[Inventory - Use Powerup page]]
        select-an-action ==input: selection==> selection-turn
        selection-turn -.Not a valid selection.-> select-an-action
        selection-turn -.m: Move.-> move-option
        selection-turn -.u: Use powerup.-> powerup-option
        end
```

### Move

```mermaid
flowchart TB
    subgraph Move
        select-dir[[Select a direction]]
        input{Check input for wall/valid selection}
        restart[[Restart level]]
        instant-powerup1{Apply instant powerup 1 - add extra life}
        instant-powerup2{Apply instant powerup 2 - add 5 points}
        assignment{Collect assignment and check for set}
        complete-set{Set completed - add 10 points}
        check-boost{Check if player has active speed boost - gets an extra move}
        finish-turn[[End turn]]
        check-pass{Check if player has completed 50% of assignments}
        you-win[[You win! - Main menu page]]

        select-dir ==input: selection==> input
        input -.Not a valid selection.-> select-dir
        input -.Selected direction hits a wall.-> select-dir
        input -.Empty square adjacent to guard.-> restart
        input -.Square with assignment.-> assignment
        assignment -.Assignment completes set.-> complete-set
        input -.Square with instant powerup 1: extra life.-> instant-powerup1
        input -.Square with instant powerup 2: 5 points.-> instant-powerup2
        input -.Empty square not adjacent to guard: move player.-> check-boost
        input -.Found the exit.-> check-pass
        check-pass -.More than 50% of assignments are complete.-> you-win
        check-pass -.Need to complete more assignments first.-> select-dir
        assignment -.No set.-> check-boost
        complete-set -.Finish action.-> check-boost
        instant-powerup1 -.Extra life added.-> check-boost
        instant-powerup2 -.5 points added.-> check-boost
        check-boost -.No active boost or on second move already.-> finish-turn
        check-boost -.Active boost and on first move.-> select-dir
        end
```

### Use Power-up

```mermaid
flowchart TB
    subgraph Use Powerup
        inventory[[Select from inventory]]
        select{Check powerup type}
        powerup1{Apply powerup 1 - kill closest guard}
        powerup2{Apply powerup 2 - speed boost}
        finish[[Player end turn]]
        go-again[[Select another action]]
        inventory ==input: powerup==> select
        select -.Not a valid selection.-> inventory
        select -.Powerup 1 - kill guard.-> powerup1
        select -.Powerup 2 - speed boost.-> powerup2
        powerup1 -.No guards to kill.-> inventory
        powerup1 -.Success: end turn.-> finish
        powerup2 -.Success: player gets 2 actions per turn now.-> go-again
        end
```

### Guards' turn

```mermaid
flowchart TB
    subgraph Guards' turn
        turn-over[[Player end turn]]
        player-move[[Player's turn: Select an action]]
        guards{Guards pick squares to move to and check new positions}
        game-over[[Restart level]]
        turn-over ==Start guard turn==> guards
        guards -.Empty square not adjacent to player.-> player-move
        guards -.Empty square adjacent to player.-> game-over
        guards -.Wall or exit in that position.-> guards
        end
```