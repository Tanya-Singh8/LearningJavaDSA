package ARRAY1D;

public class PrefixSumInSameArray {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        printArray(arr);
        int ans[] = prefixsum(arr);
        printArray(ans);

    }

    public static int[] prefixsum(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            arr[i] += arr[i - 1]; // a[i]=a[i]+a[i-1]
        }
        return arr;
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
