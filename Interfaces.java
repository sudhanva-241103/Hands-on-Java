// Interface definition
interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

// Class implementing the interface
class Rectangle implements Resizable {
    private int width;
    private int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void resizeWidth(int width) {
        this.width = width;
        System.out.println("Width resized to: " + this.width);
    }

    public void resizeHeight(int height) {
        this.height = height;
        System.out.println("Height resized to: " + this.height);
    }

    public void display() {
        System.out.println("Rectangle - Width: " + width + ", Height: " + height);
    }
}

// Main class
public class ResizableDemo {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(100, 50);
        rect.display();

        rect.resizeWidth(150);
        rect.resizeHeight(75);

        rect.display();
    }
}