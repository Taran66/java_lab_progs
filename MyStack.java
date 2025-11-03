// Objective 4a: Stack implementation
public class MyStack {
    private int[] arr;
    private int capacity;
    private int top;

    public MyStack(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        top = -1; // Stack is initially empty
    }

    // Check for Overflow
    public boolean isFull() {
        return top == capacity - 1;
    }

    // Check for Underflow
    public boolean isEmpty() {
        return top == -1;
    }

    // Push (add to top)
    public void push(int item) {
        if (isFull()) {
            System.out.println("Overflow! Stack is full.");
            return;
        }
        arr[++top] = item;
        System.out.println(item + " pushed to stack");
    }

    // Pop (remove from top)
    public int pop() {
        if (isEmpty()) {
            System.out.println("Underflow! Stack is empty.");
            return -1;
        }
        return arr[top--]; // Return top element and decrement 'top'
    }

    // Peek (look at top element without removing)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return arr[top];
    }
    
    // Print all stack elements (from top to bottom)
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.print("Stack (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        stack.printStack(); // 30 20 10
        
        System.out.println(stack.peek() + " is at the top."); // 30
        System.out.println(stack.pop() + " was popped."); // 30
        
        stack.printStack(); // 20 10
    }
}