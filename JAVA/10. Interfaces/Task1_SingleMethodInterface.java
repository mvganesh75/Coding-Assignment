/**
 * 10. Interfaces - Task 1
 * Create an interface with only one method and implement it in a class.
 * Call the method implemented.
 */
public class Task1_SingleMethodInterface {
    interface Greeting {
        void sayHello();
    }

    static class EnglishGreeting implements Greeting {
        @Override
        public void sayHello() {
            System.out.println("Hello from the implemented interface method!");
        }
    }

    public static void main(String[] args) {
        EnglishGreeting obj = new EnglishGreeting();
        obj.sayHello();
    }
}
