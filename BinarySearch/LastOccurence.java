package BinarySearch;

public class LastOccurence {
    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 5, 9, 9 };
        int target = 9;
        System.out.println(LastOcc(arr, target));
    }

    static int LastOcc(int arr[], int target) {
        int fo = -1;
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (target == arr[mid]) {
                fo = mid;
                lo = mid + 1;
            } else if (target > arr[mid]) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return fo;
    }
}
