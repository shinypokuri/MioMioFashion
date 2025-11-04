package humanResources;

public class Employee {
    private int id;
    private String name;
    private String department;
    private String jobTitle;
    private double salary;

    public Employee(int id, String name, String department, String jobTitle, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getJobTitle() { return jobTitle; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Job Title: " + jobTitle +
                ", Salary: $" + salary;
    }
}

