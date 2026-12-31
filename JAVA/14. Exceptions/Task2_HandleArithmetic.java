/**
 * 14. Exceptions - Task 2
 * Handle the ArithmeticException using try-catch block.
 */
public class Task2_HandleArithmetic {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        System.out.println("Program continues normally after try-catch.");
    }
}
