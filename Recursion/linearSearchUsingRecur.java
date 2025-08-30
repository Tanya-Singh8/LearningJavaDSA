package Recursion;

public class linearSearchUsingRecur {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 9, 5, 7 };
        int target = 740;
        System.out.println(SearchIndex(arr, arr.length, target, 0)); // searching index
        if (SearchInArray(arr, arr.length, target, 0)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    static boolean SearchInArray(int arr[], int n, int target, int idx) {
        // base case
        if (idx >= n) {
            return false;
        }

        // self work
        if (arr[idx] == target)
            return true;

        // recursive case
        return SearchInArray(arr, n, target, idx + 1);
    }

    static int SearchIndex(int arr[], int n, int target, int idx) { // returing index
        // base case
        if (idx >= n) {
            return -1;
        }

        // self work
        if (arr[idx] == target)
            return idx;

        // recursive case
        return SearchIndex(arr, n, target, idx + 1);
    }
}
