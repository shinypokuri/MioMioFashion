import java.util.Scanner;
import humanResources.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HRSystem hrSystem = new HRSystem();
        HRManager hrManager = new HRManager(hrSystem);

        int choice;
        do {
            System.out.println("\n====== Mio Mio Fashion Management System ======");
            System.out.println("1. Human Resources");
            System.out.println("2. Production");
            System.out.println("3. Design");
            System.out.println("4. Security");
            System.out.println("5. Marketing");
            System.out.println("6. Quit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    hrManager.displayMenu();
                    break;
                case 2:
                    System.out.println("Production module coming soon...");
                    break;
                case 3:
                    System.out.println("Design module coming soon...");
                    break;
                case 4:
                    System.out.println("Security module coming soon...");
                    break;
                case 5:
                    System.out.println("Marketing module coming soon...");
                    break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 6);

        scanner.close();
    }
}