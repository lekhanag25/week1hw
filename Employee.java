// Employee Class: Create an Employee class with name, basicSalary. Method: calculate gross salary (HRA=20%, DA=10%). Display final salary.
public class Employee {
    String name;
    double basicSalary;

    // Constructor
    public Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Method to calculate gross salary
    public double calculateGrossSalary() {
        double hra = 0.20 * basicSalary; // 20% HRA
        double da = 0.10 * basicSalary;  // 10% DA
        return basicSalary + hra + da;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Employee emp = new Employee("Jane Smith", 50000.0);
        double grossSalary = emp.calculateGrossSalary();
        System.out.println("Employee: " + emp.name);
        System.out.println("Basic Salary: $" + emp.basicSalary);
        System.out.println("Gross Salary: $" + grossSalary);
    }
}