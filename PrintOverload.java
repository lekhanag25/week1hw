class PrintOverload {
    public void print(int number) {
        System.out.println("Number: " + number);
    }

    public void print(String message) {
        System.out.println("Message: " + message);
    }

    public void print(int number, String message) {
        System.out.println("Number: " + number + ", Message: " + message);
    }

    public static void main(String[] args) {
        PrintOverload p = new PrintOverload();
        p.print(10);
        p.print("Hello");
        p.print(10, "Hello");
    }
}