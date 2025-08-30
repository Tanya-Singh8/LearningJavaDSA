package Recursion;

public class findAllindices {
    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 5, 6, 2 };
        int target = 5;
        findAllIndices(arr, arr.length, target, 0);
    }

    static void findAllIndices(int arr[], int n, int target, int idx) {
        // base case
        if (idx >= n)
            return;

        // self work
        if (arr[idx] == target)
            System.out.print(idx + " ");

        // recursive case
        findAllIndices(arr, n, target, idx + 1);
    }
}
