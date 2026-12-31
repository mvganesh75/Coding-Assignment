/**
 * 11. this and super - Task 2
 * Print the fields/instance members of the parent class using `super`.
 */
public class Task2_SuperFields {
    static class Parent {
        int value = 50;
        String role = "Parent Class";
    }

    static class Child extends Parent {
        int value = 100;
        String role = "Child Class";

        void displayParentMembers() {
            System.out.println("Child value: " + this.value + ", role: " + this.role);
            System.out.println("Parent value (via super): " + super.value);
            System.out.println("Parent role (via super): " + super.role);
        }
    }

    public static void main(String[] args) {
        Child child = new Child();
        child.displayParentMembers();
    }
}
