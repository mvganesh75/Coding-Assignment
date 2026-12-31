package pkg1;

/**
 * Q3: Accessing PROTECTED fields and methods from another class in the same package (pkg1).
 */
public class SamePackageProtectedTest {
    public static void main(String[] args) {
        ProtectedBase obj = new ProtectedBase();
        System.out.println(obj.protectedField);
        obj.protectedMethod();
    }
}
