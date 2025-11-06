import java.util.concurrent.RecursiveAction;
import java.util.concurrent.ForkJoinPool;

public class PMS extends RecursiveAction {
    private int[] arr;
    private int left, right;
    private static final int THRESHOLD = 10;

    public PMS(int[] arr, int left, int right) {
        this.arr = arr;
        this.left = left;
        this.right = right;
    }

    @Override
    protected void compute() {
        if (right - left < THRESHOLD) {
            mergeSort(arr, left, right);
        } else {
            int mid = (left + right) / 2;
            PMS leftTask = new PMS(arr, left, mid);
            PMS rightTask = new PMS(arr, mid + 1, right);
            invokeAll(leftTask, rightTask);
            merge(arr, left, mid, right);
        }
    }

    private void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] array = {12, 11, 13, 5, 6, 7};

        ForkJoinPool pool = new ForkJoinPool();
        PMS task = new PMS(array, 0, array.length - 1);
        pool.invoke(task);

        System.out.println("Sorted array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
