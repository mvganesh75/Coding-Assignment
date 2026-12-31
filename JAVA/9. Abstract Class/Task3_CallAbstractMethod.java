/**
 * 9. Abstract Class - Task 3
 * Create an instance for the child class in child class and call abstract methods.
 */
abstract class Shape {
    abstract void draw();
}

public class Task3_CallAbstractMethod extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle from the child class implementation.");
    }

    public static void main(String[] args) {
        Task3_CallAbstractMethod circle = new Task3_CallAbstractMethod();
        circle.draw();
    }
}
