/**
 * This demo driver class captures the user's input and tests the use of the cases 
 * for the carpet cost application.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/01/2026
 */
import java.util.Scanner;
public class CarpetCostDemo {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // Case 1: Master Room 
        System.out.print("Enter Room Name: ");
        String name1 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double len1 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width1 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost1 = keyboard.nextDouble();
        
        // Clear carriage return
        keyboard.nextLine();

        // Instantiates using a temporary RoomSize object
        RoomSize temp = new RoomSize(name1, len1, width1);
        CarpetCost masterRoom = new CarpetCost(temp, cost1);

        // Case 2: Print Master Room
        System.out.println(masterRoom);

        // Case 3 & 4: Living Room 
        System.out.print("\nEnter Room Name: ");
        String name2 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double len2 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width2 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost2 = keyboard.nextDouble();

        // Instantiate using anonymous RoomSize object inside CarpetCost constructor
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name2, len2, width2), cost2);

        // Case 5: Print Living Room 
        System.out.println(livingRoom);

        keyboard.close();
    }
}