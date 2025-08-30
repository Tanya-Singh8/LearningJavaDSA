package Sorting;

public class CountSortStable {
    public static void main(String[] args) {
        int arr[] = { 1, 4, 5, 6, 1, 4, 5 };
        System.out.println("Before Sorting ");
        Display(arr);
        System.out.println("\nAfter Sorting ");
        countSort(arr);
        Display(arr);
    }

    static void countSort(int arr[]) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int[] output = new int[n];
        int[] frq = new int[max + 1];
        for (int i = 0; i < n; i++) { // frequency array
            frq[arr[i]]++;
        }
        // Make prefix sum array of frq array

        for (int i = 1; i < frq.length; i++) {
            frq[i] += frq[i - 1];
        }
        // find the index of each element in the original array and put it in output
        // array

        for (int i = n - 1; i >= 0; i--) {
            int idx = frq[arr[i]] - 1;
            output[idx] = arr[i];
            frq[arr[i]]--;
        }
        // copy all element of output to array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    static void Display(int arr[]) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}

// Time Complexity=(n+k)
