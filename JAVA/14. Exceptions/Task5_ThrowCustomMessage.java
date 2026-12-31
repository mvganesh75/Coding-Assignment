/**
 * 14. Exceptions - Task 5
 * Write a program to throw exception with your own message.
 */
public class Task5_ThrowCustomMessage {
    public static void main(String[] args) {
        try {
            throw new IllegalArgumentException("This is my custom exception message!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception with message: " + e.getMessage());
        }
    }
}
