import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 14. Exceptions - Task 18
 * Write a program to generate SQLException.
 */
public class Task18_GenerateSQLException {
    public static void main(String[] args) {
        try {
            // Attempting to connect with an invalid JDBC URL generates SQLException
            DriverManager.getConnection("jdbc:invalid://localhost:0000/testdb");
        } catch (SQLException e) {
            System.out.println("Generated SQLException: " + e);
        }
    }
}
