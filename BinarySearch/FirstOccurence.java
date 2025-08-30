package BinarySearch;

public class FirstOccurence {
    public static void main(String[] args) {
        int arr[] = { 2, 2, 3, 5, 5, 5, 1, 0 };
        int target = 2;
        System.out.println(firstOccurence(arr, target));
    }

    static int firstOccurence(int arr[], int target) {
        int fo = -1;
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) {
                fo = mid;
                hi = mid - 1;
            } else if (target < arr[mid]) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return fo;
    }
}
