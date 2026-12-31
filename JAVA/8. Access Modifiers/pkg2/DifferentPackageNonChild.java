package pkg2;

import pkg1.ProtectedBase;

/**
 * Q3: Attempting to access PROTECTED fields and methods from a non-child class in a different package (pkg2).
 */
public class DifferentPackageNonChild {
    public static void main(String[] args) {
        ProtectedBase obj = new ProtectedBase();
        // Protected members are NOT accessible from a non-subclass in a different package.
        // Uncommenting the lines below causes a compile-time error:
        // System.out.println(obj.protectedField);
        // obj.protectedMethod();
        System.out.println("Non-child class in pkg2 cannot access protected members of pkg1.ProtectedBase: " + obj.getClass().getSimpleName());
    }
}
