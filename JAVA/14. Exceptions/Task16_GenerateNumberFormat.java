/**
 * 14. Exceptions - Task 16
 * Write a program to generate NumberFormatException.
 */
public class Task16_GenerateNumberFormat {
    public static void main(String[] args) {
        try {
            int num = Integer.parseInt("NotANumber");
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Generated NumberFormatException: " + e);
        }
    }
}
