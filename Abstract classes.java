// Abstract class
abstract class Shape {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}

// Subclass: Circle
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

// Subclass: Triangle
class Triangle extends Shape {
    double a, b, c; // sides

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    double calculateArea() {
        double s = (a + b + c) / 2; // semi-perimeter
        return Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Heron's formula
    }

    double calculatePerimeter() {
        return a + b + c;
    }
}

// Main class to test
public class ShapeDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5); // radius = 5
        System.out.println("Circle Area: " + circle.calculateArea());
        System.out.println("Circle Perimeter: " + circle.calculatePerimeter());

        Shape triangle = new Triangle(3, 4, 5); // sides = 3, 4, 5
        System.out.println("Triangle Area: " + triangle.calculateArea());
        System.out.println("Triangle Perimeter: " + triangle.calculatePerimeter());
    }
}