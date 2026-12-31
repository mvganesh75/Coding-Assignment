/**
 * 14. Exceptions - Task 1
 * Write a program to generate ArithmeticException without exception handling.
 */
public class Task1_ArithmeticWithoutHandling {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        int result = a / b; // Throws ArithmeticException: / by zero
        System.out.println("Result: " + result);
    }
}
