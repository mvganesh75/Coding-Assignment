/**
 * 14. Exceptions - Task 15
 * Write a program to generate NullPointerException.
 */
public class Task15_GenerateNullPointer {
    public static void main(String[] args) {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Generated NullPointerException: " + e);
        }
    }
}
