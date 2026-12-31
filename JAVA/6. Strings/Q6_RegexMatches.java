/**
 * Q6: Matching a String against a Regular Expression with matches().
 */
public class Q6_RegexMatches {
    public static void main(String[] args) {
        String email = "student@jalaacademy.com";
        String digits = "123456";

        System.out.println("Is digits only: " + digits.matches("\\d+"));
        System.out.println("Is valid email format: " + email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));
    }
}
