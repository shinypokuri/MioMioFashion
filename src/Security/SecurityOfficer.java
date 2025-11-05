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
}
