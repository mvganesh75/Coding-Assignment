/**
 * 14. Exceptions - Task 7
 * Write a program with finally block.
 */
public class Task7_FinallyBlock {
    public static void main(String[] args) {
        try {
            int data = 25 / 0;
            System.out.println(data);
        } catch (ArithmeticException e) {
            System.out.println("Handled exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes (for cleanup, closing resources, etc.).");
        }
    }
}
