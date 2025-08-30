package ARRAY1D;

public class ZeroAndOne {
    public static void main(String[] args) {
        int arr[] = { 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1 };
        printArray(arr);
        zeroesand_1(arr);
        printArray(arr);
    }

    public static void zeroesand_1(int[] arr) {
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                cnt++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (i < cnt) {
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
        }
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
