/**
 * 12. Constructors - Task 5
 * Try to call the constructor multiple times with the same object.
 *
 * Note: In Java, a constructor is called automatically ONLY ONCE when an object
 * is created with `new`. You cannot call a constructor again on an already-created
 * object (e.g., `obj.Task5_MultipleCallsSameObject()` is a compile-time error
 * unless a regular method with that name exists).
 * You can, however, chain constructors during a single `new` via `this()`,
 * or assign a new instance to the same reference variable.
 */
public class Task5_MultipleCallsSameObject {
    int count;

    Task5_MultipleCallsSameObject() {
        this(1); // Constructor chaining during single object creation
        System.out.println("Default constructor finished. count = " + count);
    }

    Task5_MultipleCallsSameObject(int count) {
        this.count = count;
        System.out.println("Parameterized constructor called. count = " + count);
    }

    public static void main(String[] args) {
        Task5_MultipleCallsSameObject obj = new Task5_MultipleCallsSameObject();

        // Compile-time error: cannot find symbol method Task5_MultipleCallsSameObject()
        // obj.Task5_MultipleCallsSameObject();

        // Re-assigning the reference creates a NEW object, not reusing the same object:
        obj = new Task5_MultipleCallsSameObject(99);
        System.out.println("New object count = " + obj.count);
    }
}
