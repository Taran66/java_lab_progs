// Objective 5b: Eliminate duplicate elements
import java.util.HashSet;
import java.util.ArrayList;

public class RemoveDuplicates {

    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 1, 7, 2, 4, 5, 9};
        
        // A HashSet only allows unique elements
        HashSet<Integer> seen = new HashSet<>();
        
        // We can use an ArrayList to store the unique elements in order
        ArrayList<Integer> uniqueList = new ArrayList<>();
        
        for (int element : arr) {
            // .add() returns 'true' if the element was not already in the set
            if (seen.add(element)) {
                uniqueList.add(element);
            }
        }
        
        // Print the result
        System.out.println("Original array: " + java.util.Arrays.toString(arr));
        System.out.println("Array with duplicates eliminated: " + uniqueList);
    }
}