/**
 * Q5: Searching in strings using indexOf().
 */
public class Q5_IndexOf {
    public static void main(String[] args) {
        String text = "Welcome to JALA Academy";
        System.out.println("Index of 'JALA': " + text.indexOf("JALA"));
        System.out.println("Index of 'a' from index 12: " + text.indexOf('a', 12));
        System.out.println("Index of 'Python' (not found): " + text.indexOf("Python"));
    }
}
