/**
 * Q5: Define local and global (instance/static) variables with the same name
 * and print both to understand variable scope.
 */
public class Q5_VariableScope {
    // Global (instance) variable
    int number = 100;

    public void printVariables() {
        // Local variable with the same name
        int number = 50;

        System.out.println("Local variable 'number': " + number);
        // 'this.number' refers to the instance (global) variable
        System.out.println("Global (instance) variable 'this.number': " + this.number);
    }

    public static void main(String[] args) {
        Q5_VariableScope obj = new Q5_VariableScope();
        obj.printVariables();
    }
}
