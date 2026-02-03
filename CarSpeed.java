// Car Speed Limiter: Private speed. Method: setSpeed(0-200).
public class CarSpeed {
    private int speed;

    // Method to set speed with validation
    public void setSpeed(int speed) {
        if (speed >= 0 && speed <= 200) {
            this.speed = speed;
            System.out.println("Speed set to: " + speed + " km/h");
        } else {
            System.out.println("Speed must be between 0 and 200 km/h.");
        }
    }

    // Method to get speed
    public int getSpeed() {
        return speed;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        CarSpeed car = new CarSpeed();
        car.setSpeed(100);
        System.out.println("Current speed: " + car.getSpeed() + " km/h");
        car.setSpeed(250); // Should fail
    }
}