/**
 * 9. Abstract Class - Task 1
 * Create an abstract class with abstract and non-abstract methods.
 */
abstract class Animal {
    // Abstract method (no body)
    abstract void makeSound();

    // Non-abstract (concrete) method
    void sleep() {
        System.out.println("Animal is sleeping...");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog says: Woof!");
    }
}

public class Task1_AbstractClass {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        myDog.makeSound();
        myDog.sleep();
    }
}
