/**
 * 10. Interfaces - Task 9
 * Create a PRIVATE or PROTECTED interface and print the values as above scenario.
 *
 * Note: Top-level interfaces in Java CANNOT be declared `private` or `protected`
 * (only `public` or package-private). However, a NESTED interface inside a class
 * CAN be `private` or `protected`.
 */
public class Task9_PrivateProtectedInterface {
    protected interface ProtectedNestedInterface {
        int CODE = 200;
        String STATUS = "OK";
        void printStatus();
    }

    private interface PrivateNestedInterface {
        String SECRET = "Private Interface Value";
        void showSecret();
    }

    static class Impl implements ProtectedNestedInterface, PrivateNestedInterface {
        @Override
        public void printStatus() {
            System.out.println("ProtectedNestedInterface -> CODE: " + CODE + ", STATUS: " + STATUS);
        }

        @Override
        public void showSecret() {
            System.out.println("PrivateNestedInterface -> SECRET: " + SECRET);
        }
    }

    public static void main(String[] args) {
        Impl obj = new Impl();
        obj.printStatus();
        obj.showSecret();
    }
}
