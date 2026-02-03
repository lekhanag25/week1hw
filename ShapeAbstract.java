abstract class Shape {
    public abstract double area();
    public void display() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {
    double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    public double area() {
        return length * width;
    }
}

public class ShapeAbstract {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(5, 3);
        s1.display();
        System.out.println("Circle area: " + s1.area());
        s2.display();
        System.out.println("Rectangle area: " + s2.area());
    }
}