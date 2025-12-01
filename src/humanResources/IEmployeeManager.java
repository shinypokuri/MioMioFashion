package humanResources;
public interface IEmployeeManager {
    /**
     * Adds a new employee to the system.
     * @param employee Employee object to be added.
     * @return true if successfully added, false if duplicate exists.
     */
    boolean addEmployee(Employee employee);

    /**
     * Checks if an employee with the given ID already exists.
     * @param id Employee ID to check.
     * @return true if duplicate exists, false otherwise.
     */
    boolean checkDuplicate(int id);

    /**
     * Updates a specific field of an existing employee.
     *
     * @param id          Employee ID to update.
     * @param updatedData The new information of employee.
     */
    void updateEmployee(int id, Employee updatedData);

    /**
     * Removes an employee from the system.
     *
     * @param id Employee ID to remove.
     */
    void terminateEmployee(int id);

    /**
     * Generates a payroll report for all employees.
     * The report shows each employee's ID, name, and salary,
     * calculates the total payroll, prints it to the console,
     * and saves it to a file named "PayrollReport.txt".
     */
    void generatePayrollReport();

    /**
     * Generates a summary report for a specific department.
     * The report lists all employees in the department, calculates
     * the total number of employees and average salary, prints it
     * to the console, and saves it to a file named "[Department]_Summary.txt".
     *
     * @param department The department to generate the summary for.
     */
    void viewDepartmentSummary(String department);
}

