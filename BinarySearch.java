// Objective 1: Binary Search

public class BinarySearch {
    

    public static int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2; // Find the middle element
            
            // Check if target is at the middle
            if (arr[mid] == target) {
                return mid; // Found it!
            }
            
            // If target is greater, ignore the left half
            if (arr[mid] < target) {
                left = mid + 1;
            }
            // If target is smaller, ignore the right half
            else {
                right = mid - 1;
            }
        }
        return -1; // Did not find it
    }

    public static void main(String[] args) {
        // NOTE: The array MUST be sorted for Binary Search
        int[] numbers = {1, 3, 5, 7, 8, 12, 20};
        int target = 7;
        
        int index = search(numbers, target);
        
        if (index != -1) {
            System.out.println("Binary Search: Element " + target + " found at index " + index);
        } else {
            System.out.println("Binary Search: Element " + target + " not found.");
        }
    }
}