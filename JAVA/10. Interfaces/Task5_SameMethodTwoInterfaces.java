/**
 * 10. Interfaces - Task 5
 * Create two interfaces with the same method (same signature) in both the interfaces.
 * Implement these two interfaces in one class. Call the method.
 */
public class Task5_SameMethodTwoInterfaces {
    interface InterfaceA {
        void display();
    }

    interface InterfaceB {
        void display();
    }

    static class DemoImpl implements InterfaceA, InterfaceB {
        @Override
        public void display() {
            System.out.println("Single implementation satisfies both InterfaceA and InterfaceB.");
        }
    }

    public static void main(String[] args) {
        DemoImpl obj = new DemoImpl();
        obj.display();

        InterfaceA refA = obj;
        InterfaceB refB = obj;
        refA.display();
        refB.display();
    }
}
