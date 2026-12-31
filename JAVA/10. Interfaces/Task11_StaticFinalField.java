/**
 * 10. Interfaces - Task 11
 * Create an interface with static final variable.
 */
public class Task11_StaticFinalField {
    interface Constants {
        static final double PI = 3.14159;
        static final String LANGUAGE = "Java";
    }

    public static void main(String[] args) {
        System.out.println("PI = " + Constants.PI);
        System.out.println("LANGUAGE = " + Constants.LANGUAGE);
    }
}
