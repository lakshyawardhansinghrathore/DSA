
public class QuickSort {

    // Partition method
    static int partition(int arr[], int low, int high) {

        int pivot = arr[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;

                // Swap elements
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot at correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Quick Sort method
    static void quickSort(int arr[], int low, int high) {

        if (low < high) {

            int pi = partition(arr, low, high);

            // Sort left subarray
            quickSort(arr, low, pi - 1);

            // Sort right subarray
            quickSort(arr, pi + 1, high);
        }
    }

    // Main method
    public static void main(String args[]) {

        int arr[] = {10, 7, 8, 9, 1, 5};

        System.out.println("Before Sorting:");

        for (int x : arr) {
            System.out.print(x + " ");
        }

        quickSort(arr, 0, arr.length - 1);

        System.out.println("\nAfter Sorting:");

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
