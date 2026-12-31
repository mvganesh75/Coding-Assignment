/**
 * 11. this and super - Task 6
 * Use `this()` and `super()` in methods not in constructors.
 *
 * Note: In Java, `this()` and `super()` are constructor-invocation statements and
 * are ONLY allowed as the first statement inside a constructor. Calling `this()` or
 * `super()` inside a regular method causes a compile-time error:
 * "call to this/super must be first statement in constructor".
 * However, `this.method()` and `super.method()` CAN be used inside regular methods.
 */
public class Task6_ThisSuperInMethods {
    static class Parent {
        void greet() {
            System.out.println("Hello from Parent.greet()");
        }
    }

    static class Child extends Parent {
        void helper() {
            System.out.println("Hello from Child.helper()");
        }

        void demoMethod() {
            // Compile-time error if uncommented:
            // this();
            // super();

            // Valid usage in methods: `this.method()` and `super.method()`
            this.helper();
            super.greet();
        }
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.demoMethod();
    }
}
