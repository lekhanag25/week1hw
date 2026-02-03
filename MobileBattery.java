// Mobile Battery Protection: Private batteryLevel. Methods: charge, use, getBatteryLevel() (0-100).
public class MobileBattery {
    private int batteryLevel;

    // Constructor
    public MobileBattery(int initialBattery) {
        this.batteryLevel = Math.max(0, Math.min(100, initialBattery));
    }

    // Method to charge battery
    public void charge(int percent) {
        batteryLevel += percent;
        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
        System.out.println("Charged by " + percent + "%. Battery level: " + batteryLevel + "%");
    }

    // Method to use battery
    public void use(int percent) {
        batteryLevel -= percent;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
        System.out.println("Used " + percent + "%. Battery level: " + batteryLevel + "%");
    }

    // Method to get battery level
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        MobileBattery phone = new MobileBattery(50);
        System.out.println("Initial battery: " + phone.getBatteryLevel() + "%");
        phone.charge(30);
        phone.use(20);
        phone.use(80); // Should go to 0
    }
}