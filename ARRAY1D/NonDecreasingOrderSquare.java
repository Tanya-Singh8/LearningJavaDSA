package ARRAY1D;

public class NonDecreasingOrderSquare { // increasing order
    public static void main(String[] args) {
        int arr[] = { -10, -5, -4, 1, 2 }; // input array sorted hi hai
        int[] ans = sortsquares(arr);
        print(arr);
        reverse(ans);
        print(ans);

    }

    public static int[] sortsquares(int[] arr) {
        int n = arr.length;
        int left = 0, right = n - 1;
        int[] ans = new int[n];
        int k = 0;

        while (left <= right) {
            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                ans[k++] = arr[left] * arr[left]; // arr[k]=arr[left]*arr[left];
                left++; // k++
            } else {
                ans[k++] = arr[right] * arr[right];
                right--;
            }
        }

        return ans;

    }

    public static void print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
    }

    static void reverse(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = n - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

    }

}
