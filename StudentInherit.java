// Student extends Person
public class StudentInherit extends Person {
    int rollNumber;
    int marks;

    // Constructor
    public StudentInherit(String name, int age, int rollNumber, int marks) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display all details
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Roll Number: " + rollNumber + ", Marks: " + marks);
    }

    // Main method for demonstration
    public static void main(String[] args) {
        StudentInherit student = new StudentInherit("Alice", 20, 101, 85);
        student.display();
    }
}