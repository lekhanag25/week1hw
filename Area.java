class Area {
    public double area(int side) {
        return side * side; // Square
    }

    public double area(int length, int breadth) {
        return length * breadth; // Rectangle
    }

    public double area(double radius) {
        return Math.PI * radius * radius; // Circle
    }

    public static void main(String[] args) {
        Area a = new Area();
        System.out.println("Square area: " + a.area(5));
        System.out.println("Rectangle area: " + a.area(5, 3));
        System.out.println("Circle area: " + a.area(5.0));
    }
}