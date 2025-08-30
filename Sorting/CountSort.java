package Sorting;

public class CountSort {
    public static void main(String[] args) {
        int arr[] = { 2, 2, 1, 5, 5, 4 };
        basicCountSort(arr);
        Display(arr);
    }
    // unsatble countsort

    static void basicCountSort(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int[] frq = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {
            frq[arr[i]]++;
        }
        int k = 0;
        for (int i = 0; i < frq.length; i++) {
            for (int j = 0; j < frq[i]; j++) {
                arr[k++] = i;
            }
        }
    }

    static void Display(int arr[]) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}
