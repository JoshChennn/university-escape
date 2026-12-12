/**
 * The main menu task. Select an option from the menu to play or quit, pick a level, then redirect to the main game page (not implemented yet).
 */

package comp2450.ui;
import comp2450.model.MainREPL;
import comp2450.model.Maze;
import comp2450.model.Print;

import java.util.Scanner;

public class MainMenu {
    public static Scanner scanner = new Scanner(System.in);

    public static void print_menu() {
        System.out.println(Print.CYAN + "\nMAIN MENU\n" + Print.RESET + "These are your options:");
        System.out.println("p: Play");
        System.out.println("q: Quit");
        System.out.print("Enter p or q to make your selection: ");
    }
    public static void levels_menu() {
        System.out.println(Print.CYAN + "\nLEVELS MENU\n" + Print.RESET + "Select a level:");
        MainREPL.print_maze_list();
        System.out.print("Enter a number to make your selection: ");
        int selection = Integer.parseInt(scanner.nextLine());

        // End task: go to main game page
        Maze m = MainREPL.mazes.get(selection-1);
        for (int i = 0; i < m.height; i++) {
            for (int j = 0; j < m.width; j++) {
                System.out.print(m.coords[j][i]);
            }
            System.out.println();
        }
    }
    public static void run_menu() {
        print_menu();
        String selection = scanner.nextLine();
        if (selection.equals("p")) {
            levels_menu();
        }
        else if (selection.equals("q")) {
            System.exit(0);
        }
        else {
            System.out.println(Print.RED + "\nInvalid selection, please choose either p and q." + Print.RESET);
            run_menu();
        }
    }

    public static void main(String[] args) {
        run_menu();
    }
}
