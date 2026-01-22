// Outer class
class Outer {
    void display() {
        System.out.println("This is the Outer class display method.");
    }

    // Inner class
    class Inner {
        void display() {
            System.out.println("This is the Inner class display method.");
        }
    }
}

// Main class
public class InnerClassDemo {
    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.display(); // Call outer class method

        Outer.Inner inner = outer.new Inner(); // Create inner class object
        inner.display(); // Call inner class method
    }
}