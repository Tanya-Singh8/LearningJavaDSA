package Sorting;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = { 6, 2, 3, 4, 1, 1, 5 };
        System.out.print("Array before sorting\n");
        displayArr(arr);
        quickSort(arr, 0, arr.length - 1);
        System.out.print("\nArray after sorting\n");
        displayArr(arr);
    }

    static void quickSort(int[] arr, int st, int end) {
        if (st >= end)
            return;
        int pi = partition(arr, st, end);
        quickSort(arr, st, pi - 1);
        quickSort(arr, st + 1, end);
    }

    static int partition(int arr[], int st, int end) {
        int pivot = arr[st];
        int count = 0;
        for (int i = st + 1; i <= end; i++) {
            if (arr[i] <= pivot)
                count++;
        }
        int pivotIndx = st + count;
        swap(arr, st, pivotIndx);
        int i = st, j = end;
        while (i < pivotIndx && j > pivot) {
            while (arr[i] <= pivot)
                i++;
            while (arr[j] > pivot)
                j--;

            if (i < pivotIndx && j > pivotIndx) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        return pivotIndx;
    }

    static void swap(int arr[], int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static void displayArr(int arr[]) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}

// Space Complexity=logn(impicit stack)
// In-place algorithm
// Time Complexity=Avg/best=O(nlogn) worst=O(n^2)
// Non-Stable sort
