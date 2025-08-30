package BinarySearch;

public class BinarySearchAlo {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 7, 8, 9, 10 };
        System.out.println(binarysearch(arr, 2));
    }

    static boolean binarysearch(int arr[], int target) {
        int n = arr.length;
        int lo = 0;
        int hi = n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (target == arr[mid]) {
                return true;
            }
            if (target < arr[mid]) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }

        }
        return false;
    }
}
