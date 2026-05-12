import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for size of array
        int n = sc.nextInt();

        // Create array of size n
        int[] arr = new int[n];

        // Take input for the array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // =========================
        // Logic
        // =========================
        // We need to find the second largest DISTINCT element.
        //
        // Examples:
        //
        // [10, 20, 30, 40]
        // Largest = 40
        // Second Largest = 30
        //
        // [5, 5, 5]
        // Only one distinct element exists.
        // Answer = -1
        //
        // [7, 9, 9, 3]
        // Distinct elements = 7, 9, 3
        // Largest = 9
        // Second Largest = 7
        //
        // We will maintain two variables:
        //
        // largest -> stores the largest element seen so far
        // secondLargest -> stores the second largest distinct element seen so far
        //
        // Initially both are set to -1 because:
        // - All array values are >= 1
        // - So -1 safely represents "not found yet"

        int largest = -1;
        int secondLargest = -1;

        // Traverse all elements of the array
        for (int i = 0; i < n; i++) {
            int currentElement = arr[i];

            // Case 1:
            // Current element is larger than the current largest.
            //
            // Example:
            // largest = 20, secondLargest = 10
            // currentElement = 50
            //
            // Then:
            // secondLargest becomes old largest (20)
            // largest becomes 50
            if (currentElement > largest) {
                secondLargest = largest;
                largest = currentElement;
            }

            // Case 2:
            // Current element is smaller than largest,
            // but larger than secondLargest.
            //
            // Also ensure currentElement != largest
            // so that duplicates of the largest value
            // are not considered.
            //
            // Example:
            // largest = 50, secondLargest = 20
            // currentElement = 35
            //
            // Then secondLargest becomes 35.
            else if (currentElement > secondLargest && currentElement != largest) {
                secondLargest = currentElement;
            }
        }

        // If secondLargest was never updated,
        // then no second largest distinct element exists.
        System.out.println(secondLargest);
    }
}
