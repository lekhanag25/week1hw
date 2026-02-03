class StudentOverload {
    String name;
    int age;

    public StudentOverload() {
        this.name = "Unknown";
        this.age = 0;
    }

    public StudentOverload(String name) {
        this.name = name;
        this.age = 0;
    }

    public StudentOverload(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        StudentOverload s1 = new StudentOverload();
        StudentOverload s2 = new StudentOverload("Alice");
        StudentOverload s3 = new StudentOverload("Bob", 20);
        s1.display();
        s2.display();
        s3.display();
    }
}