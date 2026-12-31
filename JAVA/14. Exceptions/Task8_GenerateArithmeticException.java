/**
 * 14. Exceptions - Task 8
 * Write a program to generate ArithmeticException.
 */
public class Task8_GenerateArithmeticException {
    public static void main(String[] args) {
        try {
            int result = 50 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Generated ArithmeticException: " + e);
        }
    }
}
