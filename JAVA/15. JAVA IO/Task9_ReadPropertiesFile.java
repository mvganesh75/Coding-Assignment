import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * 15. JAVA IO - Task 9
 * Write a program to read data from properties file.
 */
public class Task9_ReadPropertiesFile {
    public static void main(String[] args) {
        File propFile = new File("config.properties");
        try {
            if (!propFile.exists()) {
                Properties defaultProps = new Properties();
                defaultProps.setProperty("app.name", "JALA Assessment");
                defaultProps.setProperty("app.version", "1.0");
                defaultProps.setProperty("db.url", "jdbc:mysql://localhost:3306/jala");
                try (FileOutputStream fos = new FileOutputStream(propFile)) {
                    defaultProps.store(fos, "Sample Properties File");
                }
            }

            Properties props = new Properties();
            try (FileInputStream fis = new FileInputStream(propFile)) {
                props.load(fis);
            }

            System.out.println("app.name = " + props.getProperty("app.name"));
            System.out.println("app.version = " + props.getProperty("app.version"));
            System.out.println("db.url = " + props.getProperty("db.url"));
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
