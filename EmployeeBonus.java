class Employee {
    public void calculateBonus() {
        System.out.println("Base bonus");
    }
}

class Developer extends Employee {
    @Override
    public void calculateBonus() {
        System.out.println("Developer bonus: 10%");
    }
}

class Manager extends Employee {
    @Override
    public void calculateBonus() {
        System.out.println("Manager bonus: 20%");
    }
}

public class EmployeeBonus {
    public static void main(String[] args) {
        Employee e1 = new Developer();
        Employee e2 = new Manager();
        e1.calculateBonus();
        e2.calculateBonus();
    }
}