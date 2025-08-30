package ARRAY1D;

public class RotateArrayByDPlc {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50, 70, 80, 60, 200 };
        int k = 4;
        int n = arr.length;
        int ans[] = new int[n]; // using extra space
        int j = 0;
        for (int i = n - k; i < n; ++i) {
            ans[j] = arr[i];
            ++j;
        }
        for (int i = 0; i < n - k; ++i) {
            ans[j] = arr[i];
            ++j;
        }
        for (int i = 0; i < n; ++i) {
            arr[i] = ans[i];
        }
        for (int i = 0; i < n; ++i) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
    }
}
