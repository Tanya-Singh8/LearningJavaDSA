package ARRAY1D.ASSIGNMENT;

public class LargestElement {
    public static void main(String[] args) {
        int arr[] = { 1, 0, 3, 4 };
        int max = Integer.MIN_VALUE;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);

    }
}
