/**
 * Q1: Different ways of creating a String in Java.
 */
public class Q1_CreateString {
    public static void main(String[] args) {
        // 1. String literal (stored in String pool)
        String s1 = "Hello World";

        // 2. Using 'new' keyword (heap object)
        String s2 = new String("Hello Java");

        // 3. From a character array
        char[] chars = {'J', 'A', 'L', 'A'};
        String s3 = new String(chars);

        // 4. Using StringBuilder / StringBuffer
        String s4 = new StringBuilder("Academy").toString();

        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        System.out.println("s3: " + s3);
        System.out.println("s4: " + s4);
    }
}
