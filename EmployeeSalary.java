// Employee Salary Control: Private salary. Methods: setSalary(>=0), getSalary().
public class EmployeeSalary {
    private double salary;

    // Method to set salary with validation
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
            System.out.println("Salary set to: $" + salary);
        } else {
            System.out.println("Salary must be non-negative.");
        }
    }

    // Method to get salary
    public double getSalary() {
        return salary;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        EmployeeSalary emp = new EmployeeSalary();
        emp.setSalary(50000.0);
        System.out.println("Employee Salary: $" + emp.getSalary());
        emp.setSalary(-1000.0); // Should fail
    }
}