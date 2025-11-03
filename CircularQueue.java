// Objective 2b: Circular Queue
public class CircularQueue {
    private int[] arr;
    private int capacity;
    private int front;
    private int rear;
    private int size;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Check for Overflow
    public boolean isFull() {
        return size == capacity;
    }

    // Check for Underflow
    public boolean isEmpty() {
        return size == 0;
    }

    // Enqueue (add to the rear, with wrap-around)
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Overflow! Queue is full.");
            return;
        }
        // This modulo operator is the "circular" part
        rear = (rear + 1) % capacity; 
        arr[rear] = item;
        size++;
        System.out.println(item + " enqueued to queue");
    }

    // Dequeue (remove from the front, with wrap-around)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Underflow! Queue is empty.");
            return -1;
        }
        int item = arr[front];
        // This modulo operator is the "circular" part
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(3);
        
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40); // Overflow!
        
        System.out.println(q.dequeue() + " dequeued from queue"); // 10
        q.enqueue(40); // Now this works!
        
        System.out.println(q.dequeue() + " dequeued from queue"); // 20
        System.out.println(q.dequeue() + " dequeued from queue"); // 30
        System.out.println(q.dequeue() + " dequeued from queue"); // 40
        System.out.println(q.dequeue()); // Underflow!
    }
}