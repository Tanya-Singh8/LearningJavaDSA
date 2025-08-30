package ARRAY1D;

import java.util.Scanner;

public class PrefixSumEqualSuffixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter Element" + " ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        System.out.println(euqalSumPartition(arr) + " ");
    }

    public static boolean euqalSumPartition(int[] arr) {
        int total = sumArray(arr);
        int prefixsum = 0;
        for (int i = 0; i < arr.length; i++) {
            prefixsum += arr[i];

            int suffixsum = total - prefixsum;
            if (suffixsum == prefixsum) {
                return true;
            }
        }
        return false;
    }

    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
