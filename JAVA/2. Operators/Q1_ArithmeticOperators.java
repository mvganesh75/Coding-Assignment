/**
 * Q1: Function for arithmetic operators (+, -, *, /).
 */
public class Q1_ArithmeticOperators {

    public static void performArithmetic(double a, double b) {
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        if (b != 0) {
            System.out.println("Division (a / b): " + (a / b));
        } else {
            System.out.println("Division: Cannot divide by zero.");
        }
    }

    public static void main(String[] args) {
        performArithmetic(20, 5);
    }
}
