// Mobile Class: Create a Mobile class with brand, batteryPercentage. Methods: charge(int percent), useBattery(int percent). Ensure battery 0-100.
public class Mobile {
    String brand;
    int batteryPercentage;

    // Constructor
    public Mobile(String brand, int batteryPercentage) {
        this.brand = brand;
        this.batteryPercentage = Math.max(0, Math.min(100, batteryPercentage)); // Ensure 0-100
    }

    // Method to charge battery
    public void charge(int percent) {
        batteryPercentage += percent;
        if (batteryPercentage > 100) {
            batteryPercentage = 100;
        }
        System.out.println("Charged by " + percent + "%. Battery now: " + batteryPercentage + "%");
    }

    // Method to use battery
    public void useBattery(int percent) {
        batteryPercentage -= percent;
        if (batteryPercentage < 0) {
            batteryPercentage = 0;
        }
        System.out.println("Used " + percent + "%. Battery now: " + batteryPercentage + "%");
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Mobile phone = new Mobile("Samsung", 50);
        System.out.println("Initial battery: " + phone.batteryPercentage + "%");
        phone.charge(30);
        phone.useBattery(20);
        phone.useBattery(80); // Should go to 0
    }
}