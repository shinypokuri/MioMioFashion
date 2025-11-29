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
    public void updateVisitorInformation() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Update Visitor Information ---");

        System.out.print("Enter Visitor Email: ");
        String email = scanner.nextLine();

        // ✅ STOP EARLY if visitor does not exist
        Visitor found = visitorSystem.getVisitorByEmail(email);
        if (found == null) {
            System.out.println("Visitor does not exist.");
            return;
        }

        // Show current info (this matches your use case step 5)
        System.out.println("\nCurrent Visitor Information:");
        System.out.println("Name: " + found.getName());
        System.out.println("Email: " + found.getEmail());
        System.out.println("Reason: " + found.getReason());
        System.out.println("Expected For: " + found.getExpectedFor());
        System.out.println("Status: " + (found.isActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("--------------------------------------------");

        // Now ask for new fields
        System.out.print("Enter New Name (press Enter to keep current): ");
        String newName = scanner.nextLine();

        System.out.print("Enter New Reason (press Enter to keep current): ");
        String newReason = scanner.nextLine();

        System.out.print("Enter New Expected Department/Person (press Enter to keep current): ");
        String newExpectedFor = scanner.nextLine();

        System.out.print("Enter New Email (press Enter to keep current): ");
        String newEmail = scanner.nextLine();

        // Pass values to your logic
        visitorSystem.updateVisitorInfo(email, newName, newReason, newExpectedFor, newEmail);
    }


    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        int secChoice=0;

        do {
            System.out.println("\n====== Security Department Menu ======");
            System.out.println("1. Register Visitor");
            System.out.println("2. Display All Visitors");
            System.out.println("3. Check-Out Visitor");
            System.out.println("4. Check if Visitor is Active");
            System.out.println("5. Flag Suspicious Visitor");
            System.out.println("6. Cancel Flagging");
            System.out.println("7. Remove Visitor Record");
            System.out.println("8. Update Visitor Information");
            System.out.println("9. Exit to Main Menu");
            System.out.print("Enter your choice: ");
            String choiceInput = scanner.nextLine();

            try {
                secChoice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 9.");
                continue;
            }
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
                    System.out.print("Enter Visitor Email to Remove Record: ");
                    String removeEmail = scanner.nextLine();
                    visitorSystem.removeVisitor(removeEmail);
                    break;
                case 8:
                    updateVisitorInformation();
                    break;

                case 9:
                    System.out.println("Returning to main menu...");
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (secChoice != 9);
    }
}
