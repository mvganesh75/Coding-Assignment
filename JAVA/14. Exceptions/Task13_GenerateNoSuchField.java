/**
 * 14. Exceptions - Task 13
 * Write a program to generate NoSuchFieldException.
 */
public class Task13_GenerateNoSuchField {
    public int sampleField = 10;

    public static void main(String[] args) {
        try {
            Task13_GenerateNoSuchField.class.getDeclaredField("missingField");
        } catch (NoSuchFieldException e) {
            System.out.println("Generated NoSuchFieldException: " + e);
        }
    }
}
