// Objective 5a: Max Subarray Sum (Kadane's Algorithm)
public class MaxSubarraySum {

    public static int findMaxSum(int[] arr) {
        int maxSoFar = arr[0];
        int currentMax = arr[0];
        
        // Start from the second element
        for (int i = 1; i < arr.length; i++) {
            // Decide to either start a new subarray or extend the current one
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            
            // Update the overall maximum sum found so far
            maxSoFar = Math.max(maxSoFar, currentMax);
        }
        
        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] numbers = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        
        int maxSum = findMaxSum(numbers);
        System.out.println("The largest subarray sum is: " + maxSum); // Output: 6 (from [4, -1, 2, 1])
    }
}