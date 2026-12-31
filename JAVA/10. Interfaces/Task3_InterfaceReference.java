/**
 * 10. Interfaces - Task 3
 * Use Interface instances (interface reference variables) to call the implemented
 * method in the implemented class.
 */
public class Task3_InterfaceReference {
    interface Printable {
        void print();
    }

    static class Document implements Printable {
        @Override
        public void print() {
            System.out.println("Printing document via interface reference.");
        }
    }

    public static void main(String[] args) {
        Printable docRef = new Document();
        docRef.print();
    }
}
