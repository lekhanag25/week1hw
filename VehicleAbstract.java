abstract class Vehicle {
    public abstract void start();
}

class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car starts");
    }
}

class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starts");
    }
}

public class VehicleAbstract {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        v1.start();
        v2.start();
    }
}