---
title: The A-racing Maze
author: Josh Chen (chenj23@myumanitoba.ca)
date: Fall 2026
---

# Running

* The REPL can be started by running the `main` method in `MainREPL.java`.
* The main game can be started by running 

# Resources

* https://en.wikipedia.org/wiki/Read%E2%80%93eval%E2%80%93print_loop
* https://medium.com/@itay.gold/java-record-vs-interface-10fb193c14df
* https://help.bizzdesign.com/articles/#!horizzon-help/setting-the-aggregation-kind-of-a-uml-association-relationship
* https://contentlabstudy.com/soft/c-record-methods/
* https://stackoverflow.com/questions/5762491/how-to-print-color-in-console-using-system-out-println
* https://www.geeksforgeeks.org/java/how-to-solve-java-lang-classnotfoundexception-in-java/
* https://medium.com/@rahulrahatemail/user-flow-diagrams-series-parallel-connections-220cc3edaca3
* https://www.geeksforgeeks.org/java/initialize-an-arraylist-in-java/
* https://www.geeksforgeeks.org/java/system-exit-in-java/

# Changes

## Phase 1 (Part 1) - Resubmission 3

- Multiple types of storable power-ups and Item interface (not specifically for storable ones but code handles that)

## Phase 1 (Part 2) - Resubmission 1

- Consistency/REPL:
    - Updated code to accurately match domain model.
    - Maze class: added all variables and made into main game object as planned in the model.
    - Coordinate class: renamed to match diagram, simplified to only store x and y as described, added getters and setters, made an interface so all object can use the getters and setters.
    - Guard class: uses Coordinate class now instead of holding its own position. Removed speed variable from domain model since it’s turn based now.
    - Item class (renamed Powerup to Item in model to be consistent):
    - Wall class: changed to record
    - WallType enum: added
    - InstantExtraLife, InstantExtraPoints classes: added, implements Item and uses applyItem() method (renamed to match in diagram).
    - Player class: added with all of its variables, moved relevant logic into Player
    - SpeedPotion, KillPotion class: added second version of a storable powerup to fit criteria, added their classes based on diagram. SpeedPotion now gives player 2 turns in a row for a set number of turns (durationTurns), so there is no need for a “speed” int anymore
    - Set class: kept as Set, renamed AssignmentSet to Set in model to match. Renamed String title to name in model to match code and added an int to track assignmentsCompleted in the code.
    - Assignment class: added variables to track owner and if it’s completed.
    - Move interface: changed to just one move function with a Direction enum passed in
- Technical terms:
    - Updated model to use technical terms like int and void.
- Invariants:
    - The Coordinates class handles position checking, each relevant class just makes sure it has a Coordinate
    - Updated all invariants in diagram to match new variables and classes
- Immutable types:
    - Implemented Wall and all power-ups as records
- Design by contract:
    - Implemented invariants with Google Guava
    - Switched many of the methods that were in Main into Maze and other classes as appropriate.
    - The REPL still works as is with the 2 default mazes, though adding a custom maze will trigger Preconditions. Not sure if that’s a required functionality so I left it in anyway.
- Other:
    - Moved user_flows.md to `ui` package

## Phase 2 (Part 1)

- Guard turn starting task changed to solid arrow
- Added the Stack interface, LinkedListStack class, and Node class to my domain model, with invariants
- Stack interface requires the methods push, pop, peek, size, and isEmpty
- Node stores a Coordinate and nextNode

## Phase 2 (Part 2)

- Refactored whole codebase to meet have each variable and method in its relevant class and match the diagrams as closely as possible.
- Single Responsibility Principle - moved everything out of MainREPL and into individual classes so MainREPL is only responsible for the menu, each maze and other class stores its own information and methods.
- Division of code: separated codebase into UI, logic, and model packages.
- Maze variables shouldn’t have been static because they are unique to each maze
- Added 2 playable default mazes of sizes 7x7 and 15x15
- Menus have basic input validation but not complete yet
- DbC: added invariants with Guava and pre/postconditions in most classes, also not complete yet
- Code quality: added comments and updated variable names to make everything more readable