abstract class Employee {
    public abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double salary;
    public FullTimeEmployee(double salary) {
        this.salary = salary;
    }
    @Override
    public double calculateSalary() {
        return salary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hours;
    public PartTimeEmployee(double hourlyRate, int hours) {
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }
    @Override
    public double calculateSalary() {
        return hourlyRate * hours;
    }
}

public class EmployeeAbstract {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee(50000);
        Employee e2 = new PartTimeEmployee(100, 20);
        System.out.println("Full time salary: " + e1.calculateSalary());
        System.out.println("Part time salary: " + e2.calculateSalary());
    }
}