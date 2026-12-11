package gr.aueb.cf.ch2;

public class Main {

    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = 0;

        System.out.println("I am a programmer in training");
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int mul(int a, int b) {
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
