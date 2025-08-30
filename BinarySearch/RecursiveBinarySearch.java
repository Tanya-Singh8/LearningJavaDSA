package BinarySearch;

public class RecursiveBinarySearch {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 4, 5, 6, 7, 8 };
        System.out.println(recbinary(arr, 0, arr.length - 1, 5));

    }

    static boolean recbinary(int arr[], int lo, int hi, int target) {
        if (lo > hi) {
            return false;
        }
        int mid = lo + (hi - lo) / 2; // better,prevent integer overflow

        if (arr[mid] == target) {
            return true;
        } else if (target < arr[mid]) {
            return recbinary(arr, lo, mid - 1, target);
        } else {
            return recbinary(arr, mid + 1, hi, target);
        }

    }
}
