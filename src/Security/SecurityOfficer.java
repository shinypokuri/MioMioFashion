package Security;
/*
@author
Maisha Rahman Chowdhury
*/

import java.util.Scanner;
import Security.IVisitorSystem;
import humanResources.Employee;;

public class SecurityOfficer extends Employee {
    private IVisitorSystem visitorSystem;

    public SecurityOfficer(int id, String name, String department, String jobTitle, double salary, IVisitorSystem visitorSystem) {
        super(id, name, department, jobTitle, salary);
        this.visitorSystem = visitorSystem;
    }

    public void registerVisitor() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Register Visitor ---");

        System.out.print("Enter Visitor Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Visitor Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Reason for Visit: ");
        String reason = scanner.nextLine();

        System.out.print("Enter Expected Department/Person: ");
        String expectedFor = scanner.nextLine();



        visitorSystem.registerVisitor(name, email, reason, expectedFor);
    }
    public void cancelFlag() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Cancel Visitor Flag ---");

        System.out.print("Enter Visitor Email: ");
        String email = scanner.nextLine();

        visitorSystem.cancelFlag(email);
    }
    public void flagVisitor() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Flag Suspicious Visitor ---");
        System.out.print("Enter Visitor Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Reason for Flagging: ");
        String reason = scanner.nextLine();
        visitorSystem.flagVisitor(email, reason);
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        int secChoice;

        do {
            System.out.println("\n====== Security Department Menu ======");
            System.out.println("1. Register Visitor");
            System.out.println("2. Display All Visitors");
            System.out.println("3. Check-Out Visitor");
            System.out.println("4. Check if Visitor is Active");
            System.out.println("5. Flag Suspicious Visitor");
            System.out.println("6. Cancel Flagging");
            System.out.println("7. Exit to Main Menu");
            System.out.print("Enter your choice: ");
            secChoice = scanner.nextInt();
            scanner.nextLine();

            switch (secChoice) {
                case 1:
                    registerVisitor();
                    break;
                case 2:
                    visitorSystem.displayAllVisitors();
                    break;

                case 3:
                    System.out.print("Enter Visitor Email to Check Out: ");
                    String email = scanner.nextLine();
                    visitorSystem.checkOutVisitor(email);
                    break;

                case 4:
                    System.out.print("Enter Visitor Email to Check if Visitor is Active: ");
                    email = scanner.nextLine();

                    if (!visitorSystem.isValidEmail(email)) {
                        System.out.println("Invalid email format. Please try again.");
                        break;
                    }

                    boolean isActive = visitorSystem.checkActiveVisitor(email);
                    if (isActive) {
                        System.out.println("Visitor with email " + email + " is currently inside.");
                    } else {
                        System.out.println("No active visitor found with this email.");
                    }
                    break;
                case 5:
                    flagVisitor();
                    break;
                case 6:
                    cancelFlag();
                    break;
                case 7:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (secChoice != 7);
    }
}
