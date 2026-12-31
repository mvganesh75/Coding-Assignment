package pkg2;

import pkg1.ProtectedBase;

/**
 * Q3: Accessing PROTECTED fields and methods from a child class in a different package (pkg2).
 */
public class DifferentPackageChild extends ProtectedBase {
    public void accessProtected() {
        System.out.println("From child class in pkg2: " + protectedField);
        protectedMethod();
    }

    public static void main(String[] args) {
        DifferentPackageChild child = new DifferentPackageChild();
        child.accessProtected();
    }
}
