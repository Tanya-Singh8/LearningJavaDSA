package Sorting.BasicSortingTechnique;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = { 4, 7, 8, 9, 2 };
        int n = arr.length;
        insertionSort(arr, n);
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }

    public static void insertionSort(int arr[], int n) {
        for (int i = 1; i < n; i++) {
            int j = i;
            while (j > 0 && arr[j] < arr[j - 1]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
    }
}
// Space complexity=O(1)
// Time complexity=O(n^2)
// Best Case=O(n)
// In-place Algorithm
// Stable Algorithm
