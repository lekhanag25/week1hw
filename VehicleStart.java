class Vehicle {
    public void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car starting with key");
    }
}

class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starting with kick");
    }
}

public class VehicleStart {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car(), new Bike() };
        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}