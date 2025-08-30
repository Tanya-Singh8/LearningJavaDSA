package BinarySearch;

public class RotatedSortedArray {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 1, 2 };
        int target = 2;
        System.out.println(search(arr, target));

    }

    static int search(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < arr[hi]) { // mid to end is sorted
                if (target > arr[mid] && target <= arr[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            } else { // st to mid is sorted
                if (target >= arr[lo] && target < arr[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return -1;
    }
}
