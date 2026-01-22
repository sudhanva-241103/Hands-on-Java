import java.util.Scanner;

class Stack {
    private int[] stack = new int[10];
    private int top = -1;

    void push(int val) {
        if (isFull())
            System.out.println("Stack Overflow");
        else
            stack[++top] = val;
    }

    void pop() {
        if (isEmpty())
            System.out.println("Stack Underflow");
        else
            System.out.println("Popped: " + stack[top--]);
    }

    void peek() {
        if (isEmpty())
            System.out.println("Stack is Empty");
        else
            System.out.println("Top element: " + stack[top]);
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == 9;
    }

    void display() {
        if (isEmpty())
            System.out.println("Stack is Empty");
        else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++)
                System.out.print(stack[i] + " ");
            System.out.println();
        }
    }
}

public class StackExample {
    public static void main(String[] args) {
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Push\n2.Pop\n3.Peek\n4.Display\n5.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter value to push: ");
                    s.push(sc.nextInt());
                    break;
                case 2:
                    s.pop();
                    break;
                case 3:
                    s.peek();
                    break;
                case 4:
                    s.display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}