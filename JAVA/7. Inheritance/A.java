/**
 * Superclass A with 2 specific methods, 1 overridden method, and a data member.
 */
public class A {
    String role = "Data Member from Class A";

    public void methodA1() {
        System.out.println("Class A -> methodA1()");
    }

    public void methodA2() {
        System.out.println("Class A -> methodA2()");
    }

    public void display() {
        System.out.println("Overridden display() in Class A");
    }
}
