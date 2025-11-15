package humanResources;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HRSystem implements IEmployeeManager {

    private List<Employee> employees;
    private final String FILE_NAME = "employees.txt";

    public HRSystem() {
        employees = new ArrayList<>();
        loadFromFile();
    }

    // -----------------------------
    // CHECK FOR DUPLICATES
    // -----------------------------
    @Override
    public boolean checkDuplicate(int id) {
        return findEmployeeById(id) != null;
    }

    // -----------------------------
    // ADD EMPLOYEE
    // -----------------------------
    @Override
    public boolean addEmployee(Employee employee) {
        if (checkDuplicate(employee.getId())) {
            return false;
        }
        employees.add(employee);
        saveToFile();
        return true;
    }

    // -----------------------------
    // UPDATE EMPLOYEE
    // -----------------------------
    @Override
    public boolean updateEmployee(int id, Employee updatedData) {
        Employee existing = findEmployeeById(id);
        if (existing == null) return false;

        existing.setName(updatedData.getName());
        existing.setDepartment(updatedData.getDepartment());
        existing.setJobTitle(updatedData.getJobTitle());
        existing.setSalary(updatedData.getSalary());

        saveToFile();
        return true;
    }

    // -----------------------------
    // TERMINATE EMPLOYEE
    // -----------------------------
    @Override
    public void terminateEmployee(int id) {
        Employee existing = findEmployeeById(id);
        if (existing == null) return;

        employees.remove(existing);
        saveToFile();
    }

    // -----------------------------
    // DISPLAY ALL EMPLOYEES
    // -----------------------------
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees added yet.");
        } else {
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }

    // -----------------------------
    // FIND EMPLOYEE BY ID
    // -----------------------------
    public Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    // -----------------------------
    // SAVE TO FILE
    // -----------------------------
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : employees) {
                pw.println(e.getId() + "," + e.getName() + "," + e.getDepartment() + "," +
                        e.getJobTitle() + "," + e.getSalary());
            }
        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    // -----------------------------
    // LOAD FROM FILE
    // -----------------------------
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String department = parts[2];
                    String jobTitle = parts[3];
                    double salary = Double.parseDouble(parts[4]);

                    employees.add(new Employee(id, name, department, jobTitle, salary));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading employees: " + e.getMessage());
        }
    }
}
