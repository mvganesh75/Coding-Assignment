/**
 * Subclass C extending B with 2 specific methods, 1 overridden method, and a data member.
 */
public class C extends B {
    String role = "Data Member from Class C";

    public void methodC1() {
        System.out.println("Class C -> methodC1()");
    }

    public void methodC2() {
        System.out.println("Class C -> methodC2()");
    }

    @Override
    public void display() {
        System.out.println("Overridden display() in Class C");
    }
}
