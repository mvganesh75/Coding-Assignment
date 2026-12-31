/**
 * 11. this and super - Task 1
 * Print the fields/instance members of the current class using `this`
 * and without using an explicit object reference inside the instance method.
 */
public class Task1_ThisFields {
    int id = 101;
    String name = "Alice";

    void printFields() {
        // Using `this` inside an instance method without creating an object here
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
    }

    public static void main(String[] args) {
        // Calling instance method on a newly created instance
        new Task1_ThisFields().printFields();
    }
}
