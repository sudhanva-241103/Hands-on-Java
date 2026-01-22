// Custom exception class
class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String message) {
        super(message);
    }
}

public class DivisionDemo {
    // Method to perform division
    public static int divide(int a, int b) throws DivisionByZeroException {
        if (b == 0) {
            throw new DivisionByZeroException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static void main(String[] args) {
        try {
            int result = divide(10, 0);  // Change 0 to non-zero to test normal case
            System.out.println("Result: " + result);
        } catch (DivisionByZeroException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            System.out.println("Division attempt completed.");
        }
    }
}