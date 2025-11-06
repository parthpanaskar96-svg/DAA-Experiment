import java.util.Arrays;

public class QuickSortInformationRetrieval {

    // Partition function for quicksort
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];  // pivot element
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap arr[i+1] and arr[high] (pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Quick Sort function
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            // Recursively sort elements before and after partition
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Example usage for Information Retrieval: sorting document IDs
    public static void main(String[] args) {
        // Example dataset: document IDs or relevance scores
        int[] data = {45, 23, 89, 12, 90, 50, 33, 77};

        System.out.println("Unsorted data (document IDs): " + Arrays.toString(data));

        // Sort data using Quick Sort
        quickSort(data, 0, data.length - 1);

        System.out.println("Sorted data (for retrieval): " + Arrays.toString(data));
    }
}
