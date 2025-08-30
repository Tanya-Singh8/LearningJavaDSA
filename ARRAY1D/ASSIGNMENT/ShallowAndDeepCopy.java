package ARRAY1D.ASSIGNMENT;

import java.util.Arrays;

public class ShallowAndDeepCopy {
    public static void main(String[] args) {
        int[] arr = { 40, 50, 10, 80 };
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();

        int[] nums = arr; // shallow copy
        nums[0] = 90;
        nums[2] = 20;
        System.out.println(arr[0]);
        System.out.println(arr[2]);

        int[] brr = Arrays.copyOf(arr, arr.length); // deep copy
        brr[0] = 70;
        System.out.println(arr[0]);

        int[] crr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            crr[i] = arr[i];
        }
        arr[0] = 100;
        System.out.println(arr[0]);
    }
}
