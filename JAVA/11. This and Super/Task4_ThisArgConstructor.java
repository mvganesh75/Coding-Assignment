/**
 * 11. this and super - Task 4
 * Call argument constructor of current class using `this(...)`.
 */
public class Task4_ThisArgConstructor {
    Task4_ThisArgConstructor() {
        this(42, "Default-to-Arg"); // Calls 2-argument constructor of current class
        System.out.println("Default constructor finished.");
    }

    Task4_ThisArgConstructor(int num, String text) {
        System.out.println("Argument constructor called -> num=" + num + ", text=" + text);
    }

    public static void main(String[] args) {
        new Task4_ThisArgConstructor();
    }
}
