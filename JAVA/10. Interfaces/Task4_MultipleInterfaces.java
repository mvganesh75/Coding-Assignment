/**
 * 10. Interfaces - Task 4
 * Create two interfaces with one method each. Implement these two interfaces in one class.
 */
public class Task4_MultipleInterfaces {
    interface Flyable {
        void fly();
    }

    interface Swimmable {
        void swim();
    }

    static class Duck implements Flyable, Swimmable {
        @Override
        public void fly() {
            System.out.println("Duck is flying.");
        }

        @Override
        public void swim() {
            System.out.println("Duck is swimming.");
        }
    }

    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.fly();
        duck.swim();
    }
}
