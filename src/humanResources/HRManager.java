package humanResources;
import java.util.Scanner;

public class HRManager {
    private HRSystem hrSystem;
    private Scanner scanner;

    public HRManager(HRSystem hrSystem) {
        this.hrSystem = hrSystem;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- HR Department Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addEmployeeFlow();
                    break;
                case 2:
                    hrSystem.displayAllEmployees();
                    break;
                case 3:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 3);
    }

    private void addEmployeeFlow() {
        System.out.println("\n--- Add New Employee ---");
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        System.out.print("Enter Job Title: ");
        String jobTitle = scanner.nextLine();
        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();

        Employee newEmployee = new Employee(id, name, department, jobTitle, salary);

        if (hrSystem.addEmployee(newEmployee)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Employee already exists with ID: " + id);
        }
    }
}

