package Recursion;

public class MaxValueInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 9, -1 };
        System.out.println(MaxinArray(arr, 0));
    }

    static int MaxinArray(int arr[], int idx) {

        // base case
        if (idx == arr.length - 1) {
            return arr[idx];
        }

        // small problem
        int smallAns = MaxinArray(arr, idx + 1);

        // self work
        return Math.max(arr[idx], smallAns);
    }

}
