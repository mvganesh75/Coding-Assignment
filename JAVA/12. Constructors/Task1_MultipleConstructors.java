/**
 * 12. Constructors - Task 1
 * Write a class with a default constructor, one argument constructor and two argument
 * constructors. Instantiate the class to call all the constructors of that class from a main class.
 */
public class Task1_MultipleConstructors {
    static class Student {
        String name;
        int age;

        // Default constructor
        Student() {
            this.name = "Unknown";
            this.age = 0;
            System.out.println("Default constructor -> name=" + name + ", age=" + age);
        }

        // One-argument constructor
        Student(String name) {
            this.name = name;
            this.age = 18;
            System.out.println("One-arg constructor -> name=" + name + ", age=" + age);
        }

        // Two-argument constructor
        Student(String name, int age) {
            this.name = name;
            this.age = age;
            System.out.println("Two-arg constructor -> name=" + name + ", age=" + age);
        }
    }

    public static void main(String[] args) {
        new Student();
        new Student("Ravi");
        new Student("Priya", 22);
    }
}
