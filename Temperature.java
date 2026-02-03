// Temperature Safety: Private celsius. Methods: setCelsius(>=-273.15), getCelsius().
public class Temperature {
    private double celsius;

    // Method to set celsius with validation
    public void setCelsius(double celsius) {
        if (celsius >= -273.15) {
            this.celsius = celsius;
            System.out.println("Temperature set to: " + celsius + "°C");
        } else {
            System.out.println("Temperature cannot be below absolute zero (-273.15°C).");
        }
    }

    // Method to get celsius
    public double getCelsius() {
        return celsius;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Temperature temp = new Temperature();
        temp.setCelsius(25.0);
        System.out.println("Current temperature: " + temp.getCelsius() + "°C");
        temp.setCelsius(-300.0); // Should fail
    }
}