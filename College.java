// College Class: Create a College class with collegeName, location. Create 3 objects and print details using a method.
public class College {
    String collegeName;
    String location;

    // Constructor
    public College(String collegeName, String location) {
        this.collegeName = collegeName;
        this.location = location;
    }

    // Method to print details
    public void printDetails() {
        System.out.println("College Name: " + collegeName + ", Location: " + location);
    }

    // Main method for demonstration
    public static void main(String[] args) {
        College college1 = new College("Harvard University", "Cambridge, MA");
        College college2 = new College("Stanford University", "Stanford, CA");
        College college3 = new College("MIT", "Cambridge, MA");

        System.out.println("College Details:");
        college1.printDetails();
        college2.printDetails();
        college3.printDetails();
    }
}