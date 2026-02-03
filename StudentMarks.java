// Student Marks Protection: Private name, marks. Methods: setMarks(0-100), getMarks().
public class StudentMarks {
    private String name;
    private int marks;

    // Constructor
    public StudentMarks(String name) {
        this.name = name;
    }

    // Method to set marks with validation
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            System.out.println("Marks set to: " + marks);
        } else {
            System.out.println("Marks must be between 0 and 100.");
        }
    }

    // Method to get marks
    public int getMarks() {
        return marks;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        StudentMarks student = new StudentMarks("Alice");
        student.setMarks(85);
        System.out.println("Student: " + student.name + ", Marks: " + student.getMarks());
        student.setMarks(150); // Should fail
    }
}