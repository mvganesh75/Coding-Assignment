/**
 * 10. Interfaces - Task 2
 * Create an interface with two methods, but implement only one in a class.
 * Call the method implemented.
 *
 * Note: In Java, a class that implements an interface but does not implement all
 * of its abstract methods MUST be declared `abstract`. A concrete subclass
 * (or anonymous class) is then used to instantiate and call the implemented method.
 */
public class Task2_PartialImplementation {
    interface TwoMethods {
        void methodOne();
        void methodTwo();
    }

    static abstract class PartialClass implements TwoMethods {
        @Override
        public void methodOne() {
            System.out.println("Implemented methodOne() in PartialClass.");
        }
        // methodTwo() is not implemented here, so PartialClass must be abstract
    }

    static class CompleteSubClass extends PartialClass {
        @Override
        public void methodTwo() {
            System.out.println("Implemented methodTwo() in CompleteSubClass.");
        }
    }

    public static void main(String[] args) {
        PartialClass obj = new CompleteSubClass();
        obj.methodOne();
    }
}
