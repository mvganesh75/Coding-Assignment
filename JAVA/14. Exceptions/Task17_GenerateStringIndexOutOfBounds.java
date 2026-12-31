/**
 * 14. Exceptions - Task 17
 * Write a program to generate StringIndexOutOfBoundsException.
 */
public class Task17_GenerateStringIndexOutOfBounds {
    public static void main(String[] args) {
        String word = "Java";
        try {
            char ch = word.charAt(10);
            System.out.println(ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Generated StringIndexOutOfBoundsException: " + e);
        }
    }
}
