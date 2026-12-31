/**
 * Q12: Print gender (Male/Female) according to given M/F using switch.
 */
public class Q12_GenderSwitch {
    public static void main(String[] args) {
        char gender = 'M';
        switch (Character.toUpperCase(gender)) {
            case 'M':
                System.out.println("Male");
                break;
            case 'F':
                System.out.println("Female");
                break;
            default:
                System.out.println("Invalid input");
        }
    }
}
