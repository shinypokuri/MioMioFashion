import java.util.Scanner;

import Marketing.MarketingManager;
import Marketing.MarketingSystem;
import humanResources.*;
import production.*;
import Security.SecurityOfficer;
import Security.VisitorSystem;
import interfaces.IFileStorage;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HRSystem hrSystem = new HRSystem();
        HRManager hrManager = new HRManager(hrSystem);
        MarketingSystem marketingSystem = new MarketingSystem();
        MarketingManager marketingManager = new MarketingManager(marketingSystem);
        VisitorSystem visitorSystem = new VisitorSystem(); // Security subsystem

        // Design system initialization
        IFileStorage fileStorage = new FileStorageManager();
        Designer designer = new Designer("D001", "Mio Mio", "Fashion Design", "mio.mioh@miofashion.com");
        DesignManager designManager = new DesignManager(fileStorage, designer);

        int choice;
        do {
            System.out.println("\n====== ABC Fashion Management System ======");
            System.out.println("1. Human Resources");
            System.out.println("2. Production");
            System.out.println("3. Design");
            System.out.println("4. Security");
            System.out.println("5. Marketing");
            System.out.println("6. Quit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    hrManager.displayMenu();
                    break;

                case 2:
                    System.out.println("\n--- Production Department ---");
                    production.ProductionSystem productionSystem = new production.ProductionSystem();
                    production.ProductionManager productionManager = new production.ProductionManager(productionSystem);
                    productionManager.initiateBatchCreation();
                    break;

                case 3:
                    designManager.displayMenu();
                    break;

                case 4:
                    System.out.println("\n--- Security Module ---");
                    SecurityOfficer officer = new SecurityOfficer(
                            2001, "Alex Carter", "Security", "Security Officer", 42000.0, visitorSystem
                    );
                    officer.displayMenu();
                    break;
                case 5:
                    marketingManager.displayMenu(scanner);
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
