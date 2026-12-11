---
title: The A-racing Maze
author: Josh Chen (chenj23@myumanitoba.ca)
date: Fall 2026
---

# Running

* The functional application can be started by running the `main` method in `Main.java`.

# Resources

* https://en.wikipedia.org/wiki/Read%E2%80%93eval%E2%80%93print_loop
* https://medium.com/@itay.gold/java-record-vs-interface-10fb193c14df
* https://help.bizzdesign.com/articles/#!horizzon-help/setting-the-aggregation-kind-of-a-uml-association-relationship
* https://contentlabstudy.com/soft/c-record-methods/
* https://stackoverflow.com/questions/5762491/how-to-print-color-in-console-using-system-out-println
* https://www.geeksforgeeks.org/java/how-to-solve-java-lang-classnotfoundexception-in-java/
* https://medium.com/@rahulrahatemail/user-flow-diagrams-series-parallel-connections-220cc3edaca3

# Changes

## Phase 1 (Part 2) - Resubmission 1

* This will be submitted separately later.

## Phase 2 (Part 1)

* Designed 5 user flow diagrams (all diagrams can be found in the `model` folder).
* To meet the criteria of having two different types of each power-up, I added an instant power-up that gives the player 5 points as well as a save-for-later power-up that kills the closest guard.
* In order for this to work, I needed to add a point system to the domain model and a way to track the nearest guard to the domain model.
* I realized there needs to be a way to track if there is an active speed boost, so I added that to Player class in the domain model.
* I also realized there needs to be a way to track if 50% of the assignments are done to allow the player to finish the maze. I added this functionality to the Maze class in the model.