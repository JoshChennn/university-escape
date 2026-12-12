package comp2450;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MainREPL {

    public static Scanner scanner = new Scanner(System.in);
    public static Maze defaultMaze1 = new Maze(7,7);
    public static Maze defaultMaze2 = new Maze(15,15);
    public static ArrayList<Maze> mazes = new ArrayList<>(List.of(defaultMaze1, defaultMaze2));
    public static Maze selectedMaze = mazes.get(0);

    // Build default mazes
    public static void buildDefaultMaze(String filename, Maze maze) {
        File file = new File("src/main/java/comp2450/" + filename);
        try {
            Scanner scan_file = new Scanner(file);
            int currLine = 0;
            while (scan_file.hasNextLine()) {
                String line = scan_file.nextLine();
                for (int i = 0; i < line.length(); i++) {
                    maze.coords[i][currLine] = String.valueOf(line.charAt(i)) + "  ";
                }
                currLine = currLine + 1;
            }
            scan_file.close();
        } catch (FileNotFoundException fnfe) {
            System.out.println("File not found.");
        }

        // Add player to maze
        int playerX;
        int playerY;
        if (maze == defaultMaze1) {
            playerX = 1;
            playerY = 7;
        }
        else {
            playerX = 8;
            playerY = 15;
        }
        maze.player.position.x = playerX;
        maze.player.position.y = playerY;
        //maze.player = new Player(maze, playerX, playerY);
        maze.coords[playerX-1][playerY-1] = Print.BLUE + "■  " + Print.RESET;
        maze.playerAdded = true;
    }

    // User selection and formatting
    public static int get_user_selection(int highestValidNumber) {
        int input = -1;
        while (input == -1) {
            try {
                input = Integer.parseInt(scanner.nextLine());
                if (input < 1 || input > highestValidNumber) {
                    System.out.print(Print.RED + "Invalid selection. " + Print.RESET + "Please enter a valid number from 1-" + highestValidNumber + ": ");
                    input = get_user_selection(highestValidNumber);
                }
            }
            catch (InputMismatchException ime) {
                System.out.print(Print.RED + "Invalid selection. " + Print.RESET + "Please enter a valid number from 1-" + highestValidNumber + ": ");
            }
            catch (NumberFormatException nfe) {
                System.out.print(Print.RED + "Invalid selection. " + Print.RESET + "Please enter a valid number from 1-" + highestValidNumber + ": ");
            }
        }
        return input;
    }
    public static void clear_output() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public static void print_menu() {
        System.out.println(Print.CYAN + "\nMAIN MENU\n" + Print.RESET + "These are your options:");
        System.out.println("1: Mazes");
        System.out.println("2: Player");
        System.out.println("3: Guards");
        System.out.println("4: Items");
        System.out.println("5: Sets");
        System.out.println("6: Assignments");
        System.out.print("Enter a number from 1-6 to make your selection: ");
    }
    public static void print_legend() {
        System.out.println("+----------LEGEND----------+");
        System.out.println("| " + Print.BLUE + "Player: ■" + Print.RESET + "                |");
        System.out.println("| " + Print.BLUE + "End: □" + Print.RESET + "                   |");
        System.out.println("| " + Print.RED + "Enemy: ■" + Print.RESET + "                 |");
        System.out.println("| Wall: ■                  |");
        System.out.println("| " + Print.YELLOW + "Storable Power-up: ■" + Print.RESET + "     |");
        System.out.println("| " + Print.GREEN + "Instant Power-up: ■" + Print.RESET + "      |");
        System.out.println("| " + Print.PURPLE + "Assignment Type 1: ■" + Print.RESET + "     |");
        System.out.println("| " + Print.CYAN + "Assignment Type 2: ■" + Print.RESET + "     |");
        System.out.println("+--------------------------+");
    }

    // MAZE methods
    public static void print_maze_menu() {
        System.out.println(Print.CYAN + "\nMAZES\n" + Print.RESET + "There are " + mazes.size() + " mazes. You can:");
        System.out.println("1. Add a maze");
        if (!mazes.isEmpty()) {
            System.out.println("2. Show mazes");
            System.out.println("3. Remove a maze");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void print_maze_list() {
        for (int i = 0; i < mazes.size(); i++) {
            System.out.println((i+1) + ": (" + mazes.get(i).width + "x" + mazes.get(i).height + ")");
        }
    }
    public static void show_maze() {
        System.out.println(Print.CYAN + "\nMAZES" + Print.RESET);
        print_maze_list();
        System.out.print("Which maze would you like to show? ");
        int selection = get_user_selection(mazes.size());
        Maze m = mazes.get(selection-1);
        for (int i = 0; i < m.height; i++) {
            for (int j = 0; j < m.width; j++) {
                System.out.print(m.coords[j][i]);
            }
            System.out.println();
        }
    }
    public static void remove_maze() {
        System.out.println(Print.CYAN + "\nMAZES" + Print.RESET);
        print_maze_list();
        System.out.print("Which maze would you like to delete? ");
        int selection = get_user_selection(mazes.size());
        mazes.remove(mazes.get(selection-1));
        //selectedMaze.coords.remove(selectedMaze.coords.get(selection-1));
    }
    public static void run_maze_menu() {
        print_maze_menu();
        int s;
        if (mazes.size() > 0) {
            s = get_user_selection(3);
        }
        else {
            s = get_user_selection(1);
        }
        if (s == 1) {
            System.out.print("How many columns should the maze have (up to 20)? ");
            int mazeWidth = get_user_selection(20);
            System.out.print("How many rows should the maze have (up to 20)? ");
            int mazeHeight = get_user_selection(20);
            Maze maze = new Maze(mazeWidth, mazeHeight);
            mazes.add(maze);
            System.out.println(Print.GREEN + "\nMaze created successfully." + Print.RESET);
        }
        if (s == 2) {
            show_maze();
        }
        else if (s == 3) {
            remove_maze();
        }
    }

    // PLAYER methods
    public static void print_player_menu() {
        String text;
        if (!selectedMaze.playerAdded) {
            text = "The player is not added to the maze yet.";
        }
        else {
            text = "The player is at position (" + selectedMaze.player.position.x + "," + selectedMaze.player.position.y + ").";
        }
        System.out.println(Print.CYAN + "\nPLAYER\n" + Print.RESET + text + " You can:");
        if (!selectedMaze.playerAdded) {
            System.out.println("1. Add player");
        }
        else {
            System.out.println("1. Move player");
            System.out.println("2. Remove player");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void run_player_menu() {
        print_player_menu();
        int highestNumber;
        if (!selectedMaze.playerAdded) {
            highestNumber = 1;
        }
        else {
            highestNumber = 2;
        }
        int s = get_user_selection(highestNumber);
        if (s == 1 && !selectedMaze.playerAdded) {
            System.out.print("Pick the player's initial X coordinate (from 1-" + selectedMaze.width + "): ");
            int playerX = get_user_selection(selectedMaze.width);
            System.out.print("Pick the player's initial Y coordinate (from 1-" + selectedMaze.height + "): ");
            int playerY = get_user_selection(selectedMaze.height);
            selectedMaze.player = new Player(selectedMaze, playerX, playerY);
            selectedMaze.coords[playerX-1][playerY-1] = Print.BLUE + "■  " + Print.RESET;
            selectedMaze.playerAdded = true;
            System.out.println(Print.GREEN + "\nPlayer created successfully." + Print.RESET);
        }
        else if (s == 1) {
            selectedMaze.coords[selectedMaze.player.position.x-1][selectedMaze.player.position.y-1] = "□  ";
            System.out.print("Pick the player's new X coordinate (from 1-" + selectedMaze.width + "): ");
            int playerX = get_user_selection(selectedMaze.width);
            System.out.print("Pick the player's new Y coordinate (from 1-" + selectedMaze.height + "): ");
            int playerY = get_user_selection(selectedMaze.height);
            selectedMaze.coords[playerX-1][playerY-1] = Print.BLUE + "■  " + Print.RESET;
            selectedMaze.player.position.setX(playerX);
            selectedMaze.player.position.setY(playerY);
            System.out.println(Print.GREEN + "\nPlayer moved successfully." + Print.RESET);
        }
        else {
            selectedMaze.coords[selectedMaze.player.position.x-1][selectedMaze.player.position.y-1] = "□  ";
            selectedMaze.playerAdded = false;
            System.out.println(Print.GREEN + "\nPlayer removed successfully." + Print.RESET);
        }
    }

    // GUARD methods
    public static void print_guard_menu() {
        String text;
        if (selectedMaze.guards.size() == 0) {
            text = "There are no guards in the maze yet.";
        }
        else if (selectedMaze.guards.size() == 1) {
            text = "There is 1 guard in the maze.";
        }
        else {
            text = "There are " + selectedMaze.guards.size() + " guards in the maze.";
        }
        System.out.println(Print.CYAN + "\nGUARDS\n" + Print.RESET + text + " You can:");
        if (selectedMaze.guards.size() == 0) {
            System.out.println("1. Add a guard");
        }
        else {
            System.out.println("1. Add a guard");
            System.out.println("2. Remove a guard");
            System.out.println("3. Remove all guards");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void print_guard_list() {
        for (int i = 0; i < selectedMaze.guards.size(); i++) {
            System.out.println((i+1) + ": (" + selectedMaze.guards.get(i).position.x + "x" + selectedMaze.guards.get(i).position.y + ")");
        }
    }
    public static void remove_guard() {
        System.out.println(Print.CYAN + "\nGUARDS" + Print.RESET);
        print_guard_list();
        System.out.print("Which guard would you like to delete? ");
        int selection = get_user_selection(selectedMaze.guards.size());
        Guard guard = selectedMaze.guards.get(selection-1);
        selectedMaze.guards.remove(guard);
        selectedMaze.coords[guard.position.x-1][guard.position.y-1] = "□  ";
        System.out.println(Print.GREEN + "\nGuard removed successfully." + Print.RESET);
    }
    public static void remove_all_guards() {
        while (selectedMaze.guards.size() > 0) {
            selectedMaze.coords[selectedMaze.guards.get(0).position.x-1][selectedMaze.guards.get(0).position.y-1] = "□  ";
            selectedMaze.guards.remove(0);
        }
    }
    public static void run_guard_menu() {
        print_guard_menu();
        int highestNumber;
        if (selectedMaze.guards.size() == 0) {
            highestNumber = 1;
        }
        else {
            highestNumber = 3;
        }
        int s = get_user_selection(highestNumber);
        if (s == 1) {
            System.out.print("Pick the new guard's X coordinate (from 1-" + selectedMaze.width + "): ");
            int guardX = get_user_selection(selectedMaze.width);
            System.out.print("Pick the new guard' Y coordinate (from 1-" + selectedMaze.height + "): ");
            int guardY = get_user_selection(selectedMaze.height);
            Guard guard = new Guard(selectedMaze, guardX, guardY);
            selectedMaze.guards.add(guard);
            selectedMaze.coords[guardX-1][guardY-1] = Print.RED + "■  " + Print.RESET;
            System.out.println(Print.GREEN + "\nGuard created successfully." + Print.RESET);
        }
        else if (s == 2) {
            remove_guard();
        }
        else if (s == 3) {
            remove_all_guards();
            System.out.println(Print.GREEN + "\nGuards removed successfully." + Print.RESET);
        }
    }

    // ITEM methods
    public static void print_item_menu() {
        String text;
        if (selectedMaze.items.size() == 0) {
            text = "There are no items in the maze yet.";
        }
        else if (selectedMaze.guards.size() == 1) {
            text = "There is 1 item in the maze.";
        }
        else {
            text = "There are " + selectedMaze.items.size() + " items in the maze.";
        }
        System.out.println(Print.CYAN + "\nITEMS\n" + Print.RESET + text + " You can:");
        if (selectedMaze.items.size() == 0) {
            System.out.println("1. Add an item");
        }
        else {
            System.out.println("1. Add an item");
            System.out.println("2. Remove an item");
            System.out.println("3. Remove all items");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void print_item_list() {
        for (int i = 0; i < selectedMaze.items.size(); i++) {
            System.out.println((i+1) + ": (" + selectedMaze.items.get(i).getX() + "x" + selectedMaze.items.get(i).getY() + ")");
        }
    }
    public static void remove_item() {
        System.out.println(Print.CYAN + "\nITEMS" + Print.RESET);
        print_item_list();
        System.out.print("Which item would you like to delete? ");
        int selection = get_user_selection(selectedMaze.items.size());
        Item item = selectedMaze.items.get(selection-1);
        selectedMaze.items.remove(item);
        selectedMaze.coords[item.getX()-1][item.getY()-1] = "□  ";
        System.out.println(Print.GREEN + "\nItem removed successfully." + Print.RESET);
    }
    public static void remove_all_items() {
        while (!selectedMaze.items.isEmpty()) {
            selectedMaze.coords[selectedMaze.items.get(0).getX()-1][selectedMaze.items.get(0).getY()-1] = "□  ";
            selectedMaze.items.remove(0);
        }
    }
    public static void run_item_menu() {
        print_item_menu();
        int highestNumber;
        if (selectedMaze.items.isEmpty()) {
            highestNumber = 1;
        }
        else {
            highestNumber = 3;
        }
        int s = get_user_selection(highestNumber);
        if (s == 1) {
            System.out.print("Pick the new item's X coordinate (from 1-" + selectedMaze.width + "): ");
            int itemX = get_user_selection(selectedMaze.width);
            System.out.print("Pick the new item' Y coordinate (from 1-" + selectedMaze.height + "): ");
            int itemY = get_user_selection(selectedMaze.height);
            InstantExtraLife item = new InstantExtraLife(selectedMaze, new Coordinate(selectedMaze, itemX, itemY));
            selectedMaze.coords[itemX-1][itemY-1] = Print.YELLOW + "■  " + Print.RESET;
            selectedMaze.items.add(item);
            System.out.println(Print.GREEN + "\nItem created successfully." + Print.RESET);
        }
        else if (s == 2) {
            remove_item();
        }
        else if (s == 3) {
            remove_all_items();
            System.out.println(Print.GREEN + "\nItems removed successfully." + Print.RESET);
        }
    }

    // SET methods
    public static void print_set_menu() {
        System.out.println(Print.CYAN + "\nSETS\n" + Print.RESET + "There are " + selectedMaze.sets.size() + " sets. You can:");
        if (selectedMaze.sets.size() == 0) {
            System.out.println("1. Add a set");
        }
        else {
            System.out.println("1. Add a set");
            System.out.println("2. Remove a set");
            System.out.println("3. Remove all assignments in a set");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void print_set_list() {
        for (int i = 0; i < selectedMaze.sets.size(); i++) {
            System.out.println((i+1) + ": " + selectedMaze.sets.get(i).name);
        }
    }
    public static void remove_set() {
        System.out.println(Print.CYAN + "\nSETS" + Print.RESET);
        print_set_list();
        System.out.print("Which set would you like to delete? ");
        int selection = get_user_selection(selectedMaze.sets.size());
        Set set = selectedMaze.sets.get(selection-1);
        selectedMaze.sets.remove(set);
        System.out.println(Print.GREEN + "\nSet removed successfully." + Print.RESET);
    }
    public static void remove_all_in_set() {
        System.out.println(Print.CYAN + "\nSETS" + Print.RESET);
        print_set_list();
        System.out.print("Which set would you like to remove all assignments from? ");
        int selection = get_user_selection(selectedMaze.sets.size());
        Set set = selectedMaze.sets.get(selection-1);
        while (set.assignmentsInSet.size() > 0) {
            set.assignmentsInSet.remove(0);
        }
    }
    public static void run_set_menu() {
        print_set_menu();
        int highestNumber;
        if (selectedMaze.sets.size() == 0) {
            highestNumber = 1;
        }
        else {
            highestNumber = 3;
        }
        int s = get_user_selection(highestNumber);
        if (s == 1) {
            System.out.print("What would you like to name the set? ");
            String name = scanner.nextLine();
            Set set = new Set(selectedMaze, name);
            selectedMaze.sets.add(set);
            System.out.println(Print.GREEN + "\nSet created successfully." + Print.RESET);
        }
        else if (s == 2) {
            remove_set();
        }
        else if (s == 3) {
            remove_all_in_set();
            System.out.println(Print.GREEN + "\nAll assignments in set removed successfully." + Print.RESET);
        }
    }

    // ASSIGNMENT methods
    public static void print_assignment_menu() {
        System.out.println(Print.CYAN + "\nASSIGNMENTS\n" + Print.RESET + "There are " + selectedMaze.assignments.size() + " assignments. You can:");
        if (selectedMaze.assignments.size() == 0) {
            System.out.println("1. Add an assignment");
        }
        else {
            System.out.println("1. Add an assignment");
            System.out.println("2. Remove an assignment");
        }
        System.out.print("Enter a number to make your selection: ");
    }
    public static void print_assignment_list() {
        for (int i = 0; i < selectedMaze.assignments.size(); i++) {
            System.out.println((i+1) + ": " + selectedMaze.assignments.get(i).name);
        }
    }
    public static void remove_assignment() {
        System.out.println(Print.CYAN + "\nASSIGNMENTS" + Print.RESET);
        print_assignment_list();
        System.out.print("Which assignment would you like to delete? ");
        int selection = get_user_selection(selectedMaze.assignments.size());
        Assignment assignment = selectedMaze.assignments.get(selection-1);
        selectedMaze.assignments.remove(assignment);
        System.out.println(Print.GREEN + "\nAssignment removed successfully." + Print.RESET);
    }
    public static void run_assignment_menu() {
        print_assignment_menu();
        int highestNumber;
        if (selectedMaze.assignments.isEmpty()) {
            highestNumber = 1;
        }
        else {
            highestNumber = 2;
        }
        int s = get_user_selection(highestNumber);
        if (s == 1) {
            System.out.print("What would you like to name the assignment? ");
            String name = scanner.nextLine();
            System.out.println(Print.CYAN + "\nSETS" + Print.RESET);
            print_set_list();
            System.out.print("Which set would you like to add this assignment to? ");
            int selection = get_user_selection(selectedMaze.sets.size());
            Set set = selectedMaze.sets.get(selection-1);
            System.out.print("Set assignment's X coordinate: ");
            int x = get_user_selection(mazes.get(0).width);
            System.out.print("Set assignment's Y coordinate: ");
            int y = get_user_selection(mazes.get(0).height);
            Assignment assignment = new Assignment(selectedMaze, x, y, set, name);
            set.assignmentsInSet.add(assignment);
            System.out.println(Print.GREEN + "\nAssignment created successfully." + Print.RESET);
        }
        else if (s == 2) {
            remove_assignment();
        }
    }

    public static void finish_and_exit() {

    }
    
    public static void run_menu() {
        boolean end_menu = false;
        //clear_output();
        print_menu();
        int s = get_user_selection(6);
        if (s == 1) {
            run_maze_menu();
        }
        else if (s == 2) {
            if (!mazes.isEmpty()) {
                run_player_menu();
            }
            else {
                System.out.println(Print.RED + "\nThere is nowhere to put the player, please create a maze first." + Print.RESET);
                run_menu();
            }
        }
        else if (s == 3) {
            if (!mazes.isEmpty()) {
                run_guard_menu();
            }
            else {
                System.out.println(Print.RED + "\nThere is nowhere to put the guard, please create a maze first." + Print.RESET);
                run_menu();
            }
        }
        else if (s == 4) {
            if (!mazes.isEmpty()) {
                run_item_menu();
            }
            else {
                System.out.println(Print.RED + "\nThere is nowhere to put the item, please create a maze first." + Print.RESET);
                run_menu();
            }
        }
        else if (s == 5) {
            run_set_menu();
        }
        else if (s == 6) {
            if (!selectedMaze.sets.isEmpty()) {
                run_assignment_menu();
            }
            else {
                System.out.println(Print.RED + "\nThere are no sets to add this assignment to. Please add a set first." + Print.RESET);
                run_menu();
            }
        }
        else if (s == 7) {
            finish_and_exit();
        }
        else {
            end_menu = true;
        }
        if (!end_menu) {
            run_menu();
        }
    }
    public static void main(String[] args) {
        buildDefaultMaze("maze1.txt", defaultMaze1);
        buildDefaultMaze("maze2.txt", defaultMaze2);
        print_legend();
        run_menu();
        scanner.close();
    }
}