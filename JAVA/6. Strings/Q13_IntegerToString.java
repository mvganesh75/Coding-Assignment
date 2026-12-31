/**
 * Q13: Converting Integer objects to Strings.
 */
public class Q13_IntegerToString {
    public static void main(String[] args) {
        Integer obj = Integer.valueOf(2025);

        String s1 = obj.toString();
        String s2 = Integer.toString(obj);
        String s3 = String.valueOf(obj);

        System.out.println("obj.toString(): " + s1);
        System.out.println("Integer.toString(obj): " + s2);
        System.out.println("String.valueOf(obj): " + s3);
    }
}
