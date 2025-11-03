// Objective 2a: Simple Queue
public class SimpleQueue {
    private int[] arr;
    private int capacity;
    private int front;
    private int rear;
    private int size;

    public SimpleQueue(int capacity) {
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

    // Enqueue (add to the rear)
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Overflow! Queue is full.");
            return;
        }
        rear = rear + 1;
        arr[rear] = item;
        size++;
        System.out.println(item + " enqueued to queue");
    }

    // Dequeue (remove from the front)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Underflow! Queue is empty.");
            return -1; // Return a sentinel value
        }
        int item = arr[front];
        front = front + 1;
        size--;
        return item;
    }

    public static void main(String[] args) {
        SimpleQueue q = new SimpleQueue(5);
        
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        
        System.out.println(q.dequeue() + " dequeued from queue"); // 10
        System.out.println(q.dequeue() + " dequeued from queue"); // 20
        
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60); // Fills the queue
        
        q.enqueue(70); // Overflow!
    }
}