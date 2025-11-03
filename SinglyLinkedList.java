// Objective 3: Singly Linked List

// 1. Create the Node class
class Node {
    int data;
    Node next; // Pointer to the next node

    // Constructor
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// 2. Create the LinkedList class
public class SinglyLinkedList {
    Node head; // The start of the list

    // a. Insertion at the first position
    public void insertAtFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head; // Point new node to the old head
        head = newNode;      // Make the new node the new head
    }

    // b. Insertion at the last position
    public void insertAtLast(int data) {
        Node newNode = new Node(data);
        
        // If the list is empty, make new node the head
        if (head == null) {
            head = newNode;
            return;
        }
        
        // Otherwise, travel to the end of the list
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        
        // Change the next of the last node
        last.next = newNode;
    }
    
    // c. Insertion at a specific position (e.g., after the node with 'key')
    // We will insert 'data' AFTER the node containing 'key'
    public void insertAtSpecific(int key, int data) {
        Node current = head;
        // Find the node with the 'key'
        while (current != null && current.data != key) {
            current = current.next;
        }
        
        if (current == null) {
            System.out.println("Key not found.");
            return;
        }
        
        // We found the node, now insert after it
        Node newNode = new Node(data);
        newNode.next = current.next;
        current.next = newNode;
    }
    
    // d. Deletion from the first position
    public void deleteFromFirst() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        head = head.next; // Just move the head pointer
    }

    // e.f. Deletion from the last position or a specific element
    // This single method handles both by finding the node *before* the target
    public void deleteNode(int key) {
        Node temp = head;
        Node prev = null;
        
        // Case 1: The key is at the head
        if (temp != null && temp.data == key) {
            head = temp.next; // Changed head
            return;
        }
        
        // Case 2: Search for the key, keeping track of the previous node
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }
        
        // If key was not found
        if (temp == null) {
            System.out.println("Key not found.");
            return;
        }
        
        // Unlink the node from the list
        prev.next = temp.next;
    }
    
    // Helper to print the list
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        
        list.insertAtFirst(10);
        list.insertAtFirst(5);
        list.insertAtLast(20);
        list.insertAtSpecific(10, 15); // Insert 15 after 10
        
        list.printList(); // 5 -> 10 -> 15 -> 20 -> NULL
        
        list.deleteFromFirst();
        list.printList(); // 10 -> 15 -> 20 -> NULL
        
        list.deleteNode(15); // Delete specific element
        list.printList(); // 10 -> 20 -> NULL
    }
}