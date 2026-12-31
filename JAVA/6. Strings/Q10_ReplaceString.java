/**
 * Q10: Replacing characters in strings with replace().
 */
public class Q10_ReplaceString {
    public static void main(String[] args) {
        String text = "Java is fun. Java is powerful.";
        System.out.println("Replace char 'a' with 'o': " + text.replace('a', 'o'));
        System.out.println("Replace \"Java\" with \"Python\": " + text.replace("Java", "Python"));
    }
}
