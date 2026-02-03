class SalaryOverload {
    public double calculateSalary(double basic) {
        return basic;
    }

    public double calculateSalary(double basic, double bonus) {
        return basic + bonus;
    }

    public static void main(String[] args) {
        SalaryOverload s = new SalaryOverload();
        System.out.println("Salary without bonus: " + s.calculateSalary(50000));
        System.out.println("Salary with bonus: " + s.calculateSalary(50000, 5000));
    }
}