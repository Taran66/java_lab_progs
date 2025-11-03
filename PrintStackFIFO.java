// Objective 4b: Print stack in added order
public class PrintStackFIFO {
    
    // We will use the MyStack class from above
    public static void main(String[] args) {
        MyStack mainStack = new MyStack(5);
        
        // Add elements
        mainStack.push(10); // Added 1st
        mainStack.push(20); // Added 2nd
        mainStack.push(30); // Added 3rd
        
        System.out.println("Printing in LIFO (stack) order:");
        mainStack.printStack(); // 30 20 10

        // Now, print in FIFO (added) order using a helper stack
        MyStack auxStack = new MyStack(5);
        
        // 1. Pop all from mainStack and push to auxStack
        while (!mainStack.isEmpty()) {
            auxStack.push(mainStack.pop());
        }
        
        // auxStack now holds 10 (top), 20, 30
        
        // 2. Pop all from auxStack and print
        System.out.println("\nPrinting in FIFO (added) order:");
        while (!auxStack.isEmpty()) {
            System.out.print(auxStack.pop() + " "); // 10 20 30
        }
        System.out.println();
    }
}