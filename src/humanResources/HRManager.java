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
            System.out.println("3. Update Employee");
            System.out.println("4. Terminate Employment");
            System.out.println("5. Generate Payroll Report");
            System.out.println("6. View Department Summary");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1:
                    addEmployeeFlow();
                    break;
                case 2:
                    hrSystem.displayAllEmployees();
                    break;
                case 3:
                    updateEmployeeFlow();
                    break;
                case 4:
                    terminateEmployeeFlow();
                    break;
                case 5:
                    hrSystem.generatePayrollReport();
                    break;
                case 6:
                    departmentSummaryFlow();
                    break;
                case 7:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 7);
    }

    // -------------------------------
    // Department Summary Flow
    // -------------------------------
    private void departmentSummaryFlow() {
        System.out.print("Enter Department Name: ");
        scanner.nextLine(); // consume leftover newline
        String dept = scanner.nextLine();
        hrSystem.viewDepartmentSummary(dept);
    }

    // -------------------------------
    // Add Employee
    // -------------------------------
    private void addEmployeeFlow() {
        System.out.println("\n--- Add New Employee ---");
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Job Title: ");
        String jobTitle = scanner.nextLine();

        System.out.print("Enter Salary: ");
        double salary = getDoubleInput();

        Employee newEmployee = new Employee(id, name, department, jobTitle, salary);

        if (hrSystem.addEmployee(newEmployee)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Employee already exists with ID: " + id);
        }
    }

    // -------------------------------
    // Update Employee
    // -------------------------------
    private void updateEmployeeFlow() {
        System.out.println("\n--- Update Employee ---");

        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        Employee emp = hrSystem.findEmployeeById(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\nCurrent Information:");
        System.out.println(emp);

        System.out.println("\nSelect field to update:");
        System.out.println("1. Name");
        System.out.println("2. Department");
        System.out.println("3. Job Title");
        System.out.println("4. Salary");
        System.out.println("5. Cancel");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter new name: ");
                emp.setName(scanner.nextLine());
                break;
            case 2:
                System.out.print("Enter new department: ");
                emp.setDepartment(scanner.nextLine());
                break;
            case 3:
                System.out.print("Enter new job title: ");
                emp.setJobTitle(scanner.nextLine());
                break;
            case 4:
                System.out.print("Enter new salary: ");
                emp.setSalary(getDoubleInput());
                break;
            case 5:
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid choice. No changes made.");
                return;
        }
        hrSystem.updateEmployee(id, emp);
        System.out.println("Employee updated successfully!");
    }

    // -------------------------------
    // Terminate Employee
    // -------------------------------
    private void terminateEmployeeFlow() {
        System.out.println("\n--- Terminate Employment ---");

        System.out.print("Enter Employee ID: ");
        int id = getIntInput();
        Employee emp = hrSystem.findEmployeeById(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\nEmployee to be removed:");
        System.out.println(emp);

        System.out.print("Confirm termination? (y/n): ");
        char confirm = scanner.next().toLowerCase().charAt(0);

        if (confirm == 'y') {
            hrSystem.terminateEmployee(id);
            System.out.println("Employee removed successfully!");
        } else {
            System.out.println("Termination cancelled.");
        }
    }

    // -------------------------------
    // Safe input handling
    // -------------------------------
    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a valid number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}