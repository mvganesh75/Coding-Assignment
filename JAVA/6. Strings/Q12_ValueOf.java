/**
 * Q12: Converting Numbers to Strings with valueOf().
 */
public class Q12_ValueOf {
    public static void main(String[] args) {
        int num = 42;
        double pi = 3.14159;

        String sNum = String.valueOf(num);
        String sPi = String.valueOf(pi);

        System.out.println("int as String: " + sNum + " (length " + sNum.length() + ")");
        System.out.println("double as String: " + sPi + " (length " + sPi.length() + ")");
    }
}
