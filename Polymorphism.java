// Superclass
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }

    void erase() {
        System.out.println("Erasing a shape");
    }
}

// Subclass: Circle
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }

    void erase() {
        System.out.println("Erasing a Circle");
    }
}

// Subclass: Triangle
class Triangle extends Shape {
    void draw() {
        System.out.println("Drawing a Triangle");
    }

    void erase() {
        System.out.println("Erasing a Triangle");
    }
}

// Subclass: Square
class Square extends Shape {
    void draw() {
        System.out.println("Drawing a Square");
    }

    void erase() {
        System.out.println("Erasing a Square");
    }
}

// Main class
public class ShapeDemo {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();     // Polymorphism in action
        s.draw();
        s.erase();

        s = new Triangle();
        s.draw();
        s.erase();

        s = new Square();
        s.draw();
        s.erase();
    }
}