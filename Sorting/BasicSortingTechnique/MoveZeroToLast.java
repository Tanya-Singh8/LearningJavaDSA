package Sorting.BasicSortingTechnique;

public class MoveZeroToLast {
    public static void main(String[] args) {
        int arr[] = { 2, 0, 3, 20, 0, 0, 2 };
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] == 0 && arr[j + 1] != 0) { // bubble sort implementation
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}
