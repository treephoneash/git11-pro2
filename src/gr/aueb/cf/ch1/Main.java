package gr.aueb.cf.ch1;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello Coding Factory!");
        System.out.println("Welcome to Java Programming!");
        System.out.println("Join us and learn Java Programming!");

        //JavaScript
        System.out.println("Welcome to JavaScript programming!");
        System.out.println("I am a programmer in training");
    }

    public static void sayHello(String message) {
        System.out.println(message);
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int mod(int a, int b) {
        if (b == 0) return 0;
        return a % b;
    }

    public static int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}
