package Sorting.BasicSortingTechnique;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 6, 1, 1 };
        int n = arr.length;
        selectionSort(arr, n);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void selectionSort(int arr[], int n) {
        for (int i = 0; i < n - 1; i++) { // represent the current index
            int min_index = i;
            for (int j = i + 1; j < n; j++) { // find the minimumn element in unsorted part
                if (arr[j] < arr[min_index]) {
                    min_index = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }
}
// sace complexity=O(n)
// Time complexity=O(n^2)
// unsatble sort
// In-place algorithm
