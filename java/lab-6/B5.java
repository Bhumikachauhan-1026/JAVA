// Employee.java
class Employee {
    // Attributes
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: " + salary);
    }

    // Method to calculate yearly salary
    public double calculateYearlySalary() {
        return salary * 12;
    }

    // Method to update salary
    public void updateSalary(double newSalary) {
        if (newSalary > 0) {
            this.salary = newSalary;
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Invalid salary amount.");
        }
    }
}

// Main class to test Employee
public class B5{
    public static void main(String[] args) {
        // Create an Employee object
        Employee emp1 = new Employee("Alice", "Software Engineer", 50000);

        // Display details
        emp1.displayDetails();

        // Calculate yearly salary
        System.out.println("Yearly Salary: " + emp1.calculateYearlySalary());

        // Update salary
        emp1.updateSalary(60000);

        // Display updated details
        emp1.displayDetails();
    }
}