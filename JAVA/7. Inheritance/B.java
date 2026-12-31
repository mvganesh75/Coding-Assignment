/**
 * Subclass B extending A with 2 specific methods, 1 overridden method, and a data member.
 */
public class B extends A {
    String role = "Data Member from Class B";

    public void methodB1() {
        System.out.println("Class B -> methodB1()");
    }

    public void methodB2() {
        System.out.println("Class B -> methodB2()");
    }

    @Override
    public void display() {
        System.out.println("Overridden display() in Class B");
    }
}
