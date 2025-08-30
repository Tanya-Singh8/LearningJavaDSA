package Recursion;

public class IsSorted {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 6, 7 };
        System.out.println(checkSorted(arr, arr.length, 0));

    }

    static boolean checkSorted(int arr[], int n, int idx) {
        // base case
        if (idx == n - 1) {
            return true;
        }

        // self work
        if (arr[idx] > arr[idx + 1]) {
            return false;
        }

        // recursive work
        return checkSorted(arr, n, idx + 1);
    }
}
