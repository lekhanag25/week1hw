public class Student {
    String name;
    int age;
    int marks;

    public Student(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Marks: " + marks);
    }

    public static void main(String[] args) {
        Student student1 = new Student("Alice", 20, 85);
        Student student2 = new Student("Bob", 22, 90);
        student1.display();
        student2.display();
    }
}