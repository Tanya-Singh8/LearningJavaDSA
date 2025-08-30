package ARRAY1D.ASSIGNMENT;

public class DubplicateN0 {
    public static void main(String[] args) {
        int[] arr = { 4, 8, 6, 9, 5, 8, 9 };
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int j;
            for (j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    break;
                }
            }
            if (j != i)
                continue;
            for (j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                }
            }
        }
    }
}
