package pkg2;

import pkg1.PublicBase;

/**
 * Q4: Accessing PUBLIC fields and methods from a class in a different package (pkg2).
 */
public class DifferentPackagePublicTest {
    public static void main(String[] args) {
        PublicBase obj = new PublicBase();
        System.out.println(obj.publicField);
        obj.publicMethod();
    }
}
