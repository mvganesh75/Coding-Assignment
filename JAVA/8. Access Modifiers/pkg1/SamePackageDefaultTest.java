package pkg1;

/**
 * Q2: Accessing DEFAULT fields and methods from another class in the same package (pkg1).
 */
public class SamePackageDefaultTest {
    public static void main(String[] args) {
        DefaultAccessDemo obj = new DefaultAccessDemo();
        System.out.println(obj.defaultField);
        obj.defaultMethod();
    }
}
