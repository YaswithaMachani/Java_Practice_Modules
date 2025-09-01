class Employee {
    protected String name; // Protected access modifier
    protected int id;

    // Constructor
    Employee(String name, int id) {
        this.name = name; // 'this' refers to the current object's name
        this.id = id; // 'this' refers to the current object's id
    }

    // Method to calculate salary (to be overridden)
    public double calculateSalary() {
        return 0; // Default salary
    }

    // Overloaded method to display employee details
    public void display() {
        System.out.println("Employee Name: " + name + ", ID: " + id);
    }

    // Overloaded method to display with salary
    public void display(boolean showSalary) {
        System.out.println("Employee Name: " + name + ", ID: " + id);
        if (showSalary) {
            System.out.println("Salary: $" + calculateSalary());
        }
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary; // Private access modifier

    // Constructor
    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id); // Calls the constructor of Employee
        this.monthlySalary = monthlySalary; // 'this' refers to the current object's salary
    }

    // Overriding calculateSalary method
    @Override
    public double calculateSalary() {
        return monthlySalary; // Return the monthly salary
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate; // Private access modifier
    private int hoursWorked;

    // Constructor
    PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id); // Calls the constructor of Employee
        this.hourlyRate = hourlyRate; // 'this' refers to the current object's hourly rate
        this.hoursWorked = hoursWorked; // 'this' refers to the current object's hours worked
    }

    // Overriding calculateSalary method
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked; // Calculate salary based on hours worked
    }
}

// Test class
public class EmployeeTest {
    public static void main(String[] args) {
        FullTimeEmployee fte = new FullTimeEmployee("Alice", 101, 5000);
        PartTimeEmployee pte = new PartTimeEmployee("Bob", 102, 20, 80);

        // Display employee details
        fte.display(true); // Show salary
        pte.display(true); // Show salary

        // Display without salary
        fte.display(); // Show only details
        pte.display(); // Show only details
    }
}
