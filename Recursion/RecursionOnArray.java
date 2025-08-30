package Recursion;

public class RecursionOnArray {
    public static void main(String[] args) {
        int arr[] = { 5, 6, 7, 8, 9 };
        printArray(arr, 0);

    }

    static void printArray(int[] arr, int idx) {
        // base work
        if (idx == arr.length) {
            return;
        }
        // self work
        System.out.println(arr[idx]);

        // recursive work
        printArray(arr, idx + 1);
    }
}
