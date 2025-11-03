// Objective 1: Linear Search
public class LinearSearch {
    
    public static int search(int[] arr, int target) {
        // Loop through every element in the array
        for (int i = 0; i < arr.length; i++) {
            // If the current element matches the target, return its index
            if (arr[i] == target) {
                return i; // Found it!
            }
        }
        return -1; // Did not find it
    }

    public static void main(String[] args) {
        int[] numbers = {5, 8, 1, 12, 7, 3, 20};
        int target = 7;
        
        int index = search(numbers, target);
        
        if (index != -1) {
            System.out.println("Linear Search: Element " + target + " found at index " + index);
        } else {
            System.out.println("Linear Search: Element " + target + " not found.");
        }
    }
}