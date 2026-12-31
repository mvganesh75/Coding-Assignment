/**
 * 14. Exceptions - Task 10
 * Write a program to generate ClassNotFoundException.
 */
public class Task10_GenerateClassNotFound {
    public static void main(String[] args) {
        try {
            Class.forName("com.nonexistent.MissingClass");
        } catch (ClassNotFoundException e) {
            System.out.println("Generated ClassNotFoundException: " + e);
        }
    }
}
