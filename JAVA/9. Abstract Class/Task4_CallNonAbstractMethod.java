/**
 * 9. Abstract Class - Task 4
 * Create an instance for the child class in child class and call non-abstract methods.
 */
abstract class Appliance {
    abstract void operate();

    void plugIn() {
        System.out.println("Appliance is plugged into the power outlet.");
    }
}

public class Task4_CallNonAbstractMethod extends Appliance {
    @Override
    void operate() {
        System.out.println("Washing machine is operating.");
    }

    public static void main(String[] args) {
        Task4_CallNonAbstractMethod washer = new Task4_CallNonAbstractMethod();
        washer.plugIn();
    }
}
