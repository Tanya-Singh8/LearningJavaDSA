package BinarySearch;

public class RotatedBinarySearch {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 6, 1, 2 };
        System.out.println(findMinimumRotatedArray(arr));

    }

    static int findMinimumRotatedArray(int arr[]) {
        int n = arr.length;
        int lo = 0;
        int hi = n - 1;
        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] < arr[n - 1]) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return ans;
    }
}
