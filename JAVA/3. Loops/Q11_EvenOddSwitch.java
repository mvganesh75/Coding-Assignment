/**
 * Q11: Check whether a number is EVEN or ODD using switch.
 */
public class Q11_EvenOddSwitch {
    public static void main(String[] args) {
        int num = 17;
        switch (Math.abs(num) % 2) {
            case 0:
                System.out.println(num + " is EVEN.");
                break;
            case 1:
                System.out.println(num + " is ODD.");
                break;
        }
    }
}
