class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("add(int, int): " + calc.add(5, 3));
        System.out.println("add(double, double): " + calc.add(5.5, 3.2));
        System.out.println("add(int, int, int): " + calc.add(5, 3, 2));
    }
}