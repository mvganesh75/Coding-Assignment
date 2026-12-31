/**
 * 14. Exceptions - Task 9
 * Write a program to generate ArrayIndexOutOfBoundsException.
 */
public class Task9_GenerateArrayIndexOutOfBounds {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        try {
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Generated ArrayIndexOutOfBoundsException: " + e);
        }
    }
}
