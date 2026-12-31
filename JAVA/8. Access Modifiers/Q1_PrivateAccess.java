/**
 * Q1: Class with PRIVATE fields, private method, and main method.
 * Includes a subclass demonstrating that private members are not accessible from subclasses.
 */
public class Q1_PrivateAccess {
    private String secretMessage = "Private Field Value";
    private int secretCode = 999;

    private void showSecret() {
        System.out.println("Private method called! Code: " + secretCode);
    }

    public static void main(String[] args) {
        Q1_PrivateAccess obj = new Q1_PrivateAccess();
        System.out.println("Accessing private field in main: " + obj.secretMessage);
        System.out.println("Accessing private field in main: " + obj.secretCode);
        obj.showSecret();

        PrivateSubClass sub = new PrivateSubClass();
        sub.tryAccess();
    }
}

class PrivateSubClass extends Q1_PrivateAccess {
    public void tryAccess() {
        // Private members of Q1_PrivateAccess are NOT visible here.
        // Uncommenting the lines below causes a compile-time error:
        // System.out.println(secretMessage);
        // showSecret();
        System.out.println("Subclass cannot access private fields or private methods of superclass.");
    }
}
