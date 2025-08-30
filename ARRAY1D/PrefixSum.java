package ARRAY1D;

public class PrefixSum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        printArray(arr);
        int[] ans = make__Prifix_Sum(arr);
        printArray(ans);

    }

    static int[] make__Prifix_Sum(int[] arr) {
        int n = arr.length;
        int[] pref = new int[n];
        pref[0] = arr[0];

        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + arr[i]; // pref[1]=pref[0]+arr[1]
        }
        return pref;

    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
