/**
 * 10. Interfaces - Task 7
 * Create an interface and inherit it from the other interface.
 */
public class Task7_InterfaceInheritance {
    interface ParentInterface {
        void parentMethod();
    }

    interface ChildInterface extends ParentInterface {
        void childMethod();
    }

    static class InheritedImpl implements ChildInterface {
        @Override
        public void parentMethod() {
            System.out.println("Implemented parentMethod() from ParentInterface.");
        }

        @Override
        public void childMethod() {
            System.out.println("Implemented childMethod() from ChildInterface.");
        }
    }

    public static void main(String[] args) {
        ChildInterface obj = new InheritedImpl();
        obj.parentMethod();
        obj.childMethod();
    }
}
