import java.util.Scanner;

public class QuickSelectKSmallLarge {

    // Partition the array around the pivot.
    public static int partition(int[] arr, int low, int high) {
        // Select the last element as the pivot.
        int pivot = arr[high];
        // Position of the last element smaller than pivot.
        int i = low - 1;
        // Traverse the array.
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j].
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Place pivot in its correct position.
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // Find the element at the target index using Quickselect.
    public static int quickSelect(int[] arr, int low, int high, int targetIndex) {
        while (low <= high) {
            // Partition the array and get pivot position.
            int pivotIndex = partition(arr, low, high);
            // Target element found.
            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            }
            // Search the left side.
            else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            }
            // Search the right side.
            else {
                low = pivotIndex + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size!");
            input.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter k: ");
        int k = input.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");

        } else {

            // Convert k to zero-based indexes.
            int smallestIndex = k - 1; // 3-1= 2 index
            int largestIndex = n - k;  // 6-3= 3 index

            // Create separate copies for each search.
            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();

            // Find kth smallest element.
            int kthSmallest = quickSelect(smallestArray, 0, n - 1, smallestIndex);

            // Find kth largest element.
            int kthLargest = quickSelect(largestArray, 0, n - 1, largestIndex);

            System.out.println("\n--- Results ---");
            System.out.println(k + "th smallest element: " + kthSmallest);
            System.out.println(k + "th largest element: " + kthLargest);
        }

        input.close();
    }
}

