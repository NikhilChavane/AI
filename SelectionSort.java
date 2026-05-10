// Simple Selection Sort using Greedy Approach

public class SelectionSort {

    public static void main(String[] args) {

        // Array elements
        int arr[] = {5, 3, 8, 1, 2};

        int n = arr.length;

        // Selection Sort
        for (int i = 0; i < n - 1; i++) {

            // Assume current index is minimum
            int min = i;

            // Find smallest element
            for (int j = i + 1; j < n; j++) {

                if (arr[j] < arr[min]) {

                    min = j;
                }
            }

            // Swap elements
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }

        // Print sorted array
        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}