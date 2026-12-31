/**
 * 14. Exceptions - Task 14
 * Write a program to generate NoSuchMethodException.
 */
public class Task14_GenerateNoSuchMethod {
    public void existingMethod() {
    }

    public static void main(String[] args) {
        try {
            Task14_GenerateNoSuchMethod.class.getDeclaredMethod("missingMethod");
        } catch (NoSuchMethodException e) {
            System.out.println("Generated NoSuchMethodException: " + e);
        }
    }
}
