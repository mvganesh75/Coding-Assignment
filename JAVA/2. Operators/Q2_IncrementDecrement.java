/**
 * Q2: Method for increment and decrement operators (++, --).
 */
public class Q2_IncrementDecrement {

    public static void demonstrateIncDec(int x) {
        System.out.println("Initial x: " + x);
        System.out.println("Post-increment (x++): " + (x++) + " -> now x is " + x);
        System.out.println("Pre-increment (++x): " + (++x) + " -> now x is " + x);
        System.out.println("Post-decrement (x--): " + (x--) + " -> now x is " + x);
        System.out.println("Pre-decrement (--x): " + (--x) + " -> now x is " + x);
    }

    public static void main(String[] args) {
        demonstrateIncDec(10);
    }
}
