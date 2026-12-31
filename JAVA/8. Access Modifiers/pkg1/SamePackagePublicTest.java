package pkg1;

/**
 * Q4: Accessing PUBLIC fields and methods from another class in the same package (pkg1).
 */
public class SamePackagePublicTest {
    public static void main(String[] args) {
        PublicBase obj = new PublicBase();
        System.out.println(obj.publicField);
        obj.publicMethod();
    }
}
