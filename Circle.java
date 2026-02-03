// Circle Class: Create a Circle class with radius. Method: calculate area. Use object to print area.
public class Circle {
    double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        double area = circle.calculateArea();
        System.out.println("Radius: " + circle.radius);
        System.out.println("Area: " + area);
    }
}