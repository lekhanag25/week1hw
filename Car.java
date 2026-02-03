// Car Class: Create a Car class with brand, model, price. Method: displayDetails().
public class Car {
    String brand;
    String model;
    double price;

    // Constructor
    public Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Method to display details
    public void displayDetails() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Price: $" + price);
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 25000.0);
        car.displayDetails();
    }
}