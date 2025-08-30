package Sorting.BasicSortingTechnique;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[] = { 3, 5, 6, 7, 1 };
        bubbleSort(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void bubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Space Complexity=O(1)
    // Time Complexity=O(n^2)
    // stable Sort
    // In-Place Algorithm
    // Best Case=O(n)
}
