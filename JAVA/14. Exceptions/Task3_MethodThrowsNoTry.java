/**
 * 14. Exceptions - Task 3
 * Write a method which throws exception, Call that method in main class without try block.
 */
public class Task3_MethodThrowsNoTry {
    static void checkStatus() throws Exception {
        throw new Exception("Exception thrown from checkStatus() method");
    }

    public static void main(String[] args) throws Exception {
        // Calling method without try-catch by declaring `throws Exception` on main
        checkStatus();
    }
}
