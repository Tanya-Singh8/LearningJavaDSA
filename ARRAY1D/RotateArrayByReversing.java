package ARRAY1D;

public class RotateArrayByReversing {
    public static void main(String[] args) {
        int arr[] = { 10, 2, 0, 30, 40, 50 };
        int n = arr.length;
        int k = 4;
        print(arr, n);
        reverse(arr, 0, n - k - 1);// left
        reverse(arr, n - k, n - 1);// right
        reverse(arr, 0, n - 1);// complete array
        print(arr, n);
    }

    public static void reverse(int arr[], int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void print(int arr[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
    }
}
