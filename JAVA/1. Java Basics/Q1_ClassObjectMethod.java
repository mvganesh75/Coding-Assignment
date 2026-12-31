/**
 * Q1: Demonstrates how to create a class, object, method, and its signature.
 */
public class Q1_ClassObjectMethod {

    // Instance variable
    String message = "Hello from Q1_ClassObjectMethod!";

    /**
     * Method signature: displayMessage(String)
     * Access modifier: public, Return type: void, Name: displayMessage, Parameter: String user
     */
    public void displayMessage(String user) {
        System.out.println("User: " + user + " | " + message);
    }

    public static void main(String[] args) {
        // Creating an object of the class using 'new' keyword
        Q1_ClassObjectMethod obj = new Q1_ClassObjectMethod();

        // Calling the method using the object reference
        obj.displayMessage("Java Learner");
    }
}
