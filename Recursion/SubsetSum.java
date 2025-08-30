package Recursion;

public class SubsetSum {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 5 };
        subsetsum(arr, arr.length, 0, 0);
    }

    static void subsetsum(int arr[], int n, int idx, int currSum) {
        if (idx >= n) {
            System.out.println(currSum);
            return;
        }
        subsetsum(arr, n, idx + 1, currSum + arr[idx]); // include
        subsetsum(arr, n, idx + 1, currSum); // exclude
    }
}
