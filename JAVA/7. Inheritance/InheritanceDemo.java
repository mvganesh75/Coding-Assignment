/**
 * Demonstrates multilevel inheritance, method overriding, and runtime polymorphism
 * with methods vs data members.
 */
public class InheritanceDemo {
    public static void main(String[] args) {
        // 1. Create objects for A, B, and C and call every method using its own object
        System.out.println("=== Calling methods on A's object ===");
        A objA = new A();
        objA.methodA1();
        objA.methodA2();
        objA.display();

        System.out.println("\n=== Calling methods on B's object ===");
        B objB = new B();
        objB.methodA1();
        objB.methodA2();
        objB.methodB1();
        objB.methodB2();
        objB.display();

        System.out.println("\n=== Calling methods on C's object ===");
        C objC = new C();
        objC.methodA1();
        objC.methodA2();
        objC.methodB1();
        objC.methodB2();
        objC.methodC1();
        objC.methodC2();
        objC.display();

        // 2. Call overridden method with superclass reference to B and C objects
        System.out.println("\n=== Runtime Polymorphism (Methods) ===");
        A refB = new B();
        A refC = new C();
        refB.display(); // Calls B's display()
        refC.display(); // Calls C's display()

        // 3. Data members with own objects and superclass references
        System.out.println("\n=== Data Members (No Runtime Polymorphism for Fields) ===");
        System.out.println("objA.role: " + objA.role);
        System.out.println("objB.role: " + objB.role);
        System.out.println("objC.role: " + objC.role);
        System.out.println("refB.role (A ref -> B obj): " + refB.role); // Prints A's role
        System.out.println("refC.role (A ref -> C obj): " + refC.role); // Prints A's role
    }
}
