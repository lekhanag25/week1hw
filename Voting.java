// Voting Eligibility: Private age. Methods: setAge(>0), isEligible() (>=18).
public class Voting {
    private int age;

    // Method to set age with validation
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
            System.out.println("Age set to: " + age);
        } else {
            System.out.println("Age must be positive.");
        }
    }

    // Method to check eligibility
    public boolean isEligible() {
        return age >= 18;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Voting voter = new Voting();
        voter.setAge(20);
        System.out.println("Age: " + voter.age + ", Eligible to vote: " + voter.isEligible());
        voter.setAge(16);
        System.out.println("Age: " + voter.age + ", Eligible to vote: " + voter.isEligible());
    }
}