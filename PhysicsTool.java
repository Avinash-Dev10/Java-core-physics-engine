import java.util.Scanner;

public class PhysicsTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n--- HYD TECH SOLUTIONS: Physics Logic Engine ---");
            System.out.println("1. Calculate Force (F=ma)");
            System.out.println("2. Exit System");
            System.out.print("Select an option: ");
            
            int choice = sc.nextInt();
            
            if (choice == 1) {
                System.out.print("Enter Mass (kg): ");
                double m = sc.nextDouble();
                System.out.print("Enter Acceleration (m/s^2): ");
                double a = sc.nextDouble();
                System.out.println(">>> Resultant Force: " + (m * a) + " N");
            } else if (choice == 2) {
                keepRunning = false;
                System.out.println("Shutting down system... Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}