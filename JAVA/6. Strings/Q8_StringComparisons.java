/**
 * Q8: Comparing strings using equalsIgnoreCase(), startsWith(), endsWith(), and compareTo().
 */
public class Q8_StringComparisons {
    public static void main(String[] args) {
        String s1 = "JALA Academy";
        String s2 = "jala academy";

        System.out.println("equalsIgnoreCase: " + s1.equalsIgnoreCase(s2));
        System.out.println("startsWith(\"JALA\"): " + s1.startsWith("JALA"));
        System.out.println("endsWith(\"Academy\"): " + s1.endsWith("Academy"));
        System.out.println("compareTo(\"JALA Academy\"): " + s1.compareTo("JALA Academy"));
        System.out.println("compareTo(s2): " + s1.compareTo(s2));
    }
}
