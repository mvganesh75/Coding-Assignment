/**
 * 10. Interfaces - Task 8
 * Create a PUBLIC interface with fields and methods, fields should have values assigned.
 * Implement this interface to some class and print the values of the interface fields
 * and call the interface methods.
 */
public class Task8_PublicInterface implements PublicSampleInterface {
    @Override
    public void showInfo() {
        System.out.println("Inside showInfo() of Task8_PublicInterface.");
    }

    public static void main(String[] args) {
        Task8_PublicInterface obj = new Task8_PublicInterface();
        System.out.println("APP_NAME: " + PublicSampleInterface.APP_NAME);
        System.out.println("MAX_USERS: " + MAX_USERS);
        obj.showInfo();
    }
}
