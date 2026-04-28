import java.util.Random;

public class Sorter {
    // Creation of a random array
    public int[] generateRandomArray(int size) {
        Random rd = new Random(); // Исправлена опечатка в создании объекта
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) { // Исправлена опечатка в цикле
            arr[i] = rd.nextInt(1000);
        }
        return arr;
    }

    // Bubble Sort
    public void basicSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            // The inner loop compares neighboring elements [cite: 16]
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // (swap) [cite: 14, 16]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Merge Sort
    public void advancedSort(int[] arr) {
        if (arr.length < 2) return;
        divideAndMerge(arr, 0, arr.length - 1);
    }

    private void divideAndMerge(int[] arr, int start, int end) {
        if (start < end) {
            int mid = (start + end) / 2; // Finding middle [cite: 37]
            divideAndMerge(arr, start, mid); // Dividing left part [cite: 34]
            divideAndMerge(arr, mid + 1, end); // Dividing left part [cite: 34]
            merge(arr, start, end, mid); // Merge [cite: 35, 36]
        }
    }

    private void merge(int[] arr, int start, int end, int mid) {
        int[] left = new int[mid - start + 1];
        int[] right = new int[end - mid];
        for (int i = 0; i < left.length; i++) left[i] = arr[start + i];
        for (int j = 0; j < right.length; j++) right[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = start;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) arr[k++] = left[i++];
            else arr[k++] = right[j++];
        }
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }
}