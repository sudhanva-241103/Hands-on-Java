class MyPoint {
    private int x;
    private int y;

    // Default constructor
    public MyPoint() {
        this.x = 0;
        this.y = 0;
    }

    // Overloaded constructor
    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Set both x and y
    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Get both x and y as int array
    public int[] getXY() {
        return new int[]{x, y};
    }

    // toString method
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // Distance to another point by coordinates
    public double distance(int x, int y) {
        int dx = this.x - x;
        int dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Distance to another MyPoint
    public double distance(MyPoint another) {
        return distance(another.x, another.y);
    }

    // Distance to origin (0,0)
    public double distance() {
        return distance(0, 0);
    }
}

public class TestMyPoint {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(); // default (0,0)
        MyPoint p2 = new MyPoint(3, 4);

        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);

        p1.setXY(1, 1);
        System.out.println("After p1.setXY(1,1), p1: " + p1);

        int[] coords = p2.getXY();
        System.out.println("p2 coordinates from getXY(): (" + coords[0] + ", " + coords[1] + ")");

        System.out.printf("Distance p1 to (0,0): %.2f\n", p1.distance());
        System.out.printf("Distance p1 to (3,4): %.2f\n", p1.distance(3, 4));
        System.out.printf("Distance p1 to p2: %.2f\n", p1.distance(p2));
    }
}