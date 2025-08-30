package Recursion;

public class SumOfElementInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 1, 1 };
        System.out.println(SumOfElement(arr, 0));
    }

    static int SumOfElement(int arr[], int idx) {
        // base case
        if (idx == arr.length) {
            return 0;
        }

        // recursive work
        int smallAns = SumOfElement(arr, idx + 1);

        // self work
        return smallAns + arr[idx];
    }
}
