/**
 * Covers Static Assessment Q1 - Q7:
 * 1. 2 static variables, 2 instance variables, 2 static methods, 2 instance methods, and main.
 * 2. Print instance variables in static methods (via object reference).
 * 3. Print static variables in instance methods (directly).
 * 4. Call instance methods in static methods (via object reference).
 * 5. Call static methods in instance methods (directly).
 * 6. Print all static and instance variables in main method.
 * 7. Call static methods and instance methods in main method.
 */
public class StaticDemo {
    // 2 static variables
    static int staticCount = 100;
    static String staticTitle = "JALA Academy";

    // 2 instance variables
    int instanceId = 1;
    String instanceName = "Java Student";

    // Static Method 1: prints instance variables (requires an object) and calls instance method
    public static void staticMethodOne(StaticDemo obj) {
        System.out.println("--- Inside staticMethodOne ---");
        // Q2: Print instance variables in static method
        System.out.println("Instance ID: " + obj.instanceId);
        System.out.println("Instance Name: " + obj.instanceName);
        // Q4: Call instance method in static method
        obj.instanceMethodOne();
    }

    // Static Method 2
    public static void staticMethodTwo() {
        System.out.println("--- Inside staticMethodTwo ---");
        System.out.println("Static Count: " + staticCount + ", Static Title: " + staticTitle);
    }

    // Instance Method 1: prints static variables and calls static method
    public void instanceMethodOne() {
        System.out.println("--- Inside instanceMethodOne ---");
        // Q3: Print static variables in instance method
        System.out.println("Static Count: " + staticCount);
        System.out.println("Static Title: " + staticTitle);
    }

    // Instance Method 2: calls static method
    public void instanceMethodTwo() {
        System.out.println("--- Inside instanceMethodTwo ---");
        // Q5: Call static method in instance method
        staticMethodTwo();
    }

    public static void main(String[] args) {
        StaticDemo demo = new StaticDemo();

        // Q6: Print all static and instance variables in main method
        System.out.println("=== Q6: Variables in main ===");
        System.out.println("staticCount: " + staticCount);
        System.out.println("staticTitle: " + staticTitle);
        System.out.println("instanceId: " + demo.instanceId);
        System.out.println("instanceName: " + demo.instanceName);

        // Q7: Call static methods and instance methods in main method
        System.out.println("\n=== Q7: Calling methods in main ===");
        staticMethodOne(demo);
        staticMethodTwo();
        demo.instanceMethodOne();
        demo.instanceMethodTwo();
    }
}
