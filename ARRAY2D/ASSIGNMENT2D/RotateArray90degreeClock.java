package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class RotateArray90degreeClock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter row and column "); // taking input
        int r = sc.nextInt();
        int c = sc.nextInt();
        int matrix[][] = new int[r][c];
        System.err.println("Enter matrix value");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        sc.close();
        System.out.println("Rotated Array by 90 degree ClockWise");
        rotate(matrix, c);
        printArray(matrix);
    }

    public static void rotate(int arr[][], int n) { // rotating matrix
        // transpose
        trans_in_place(arr, n, n);
        // reverse each row
        for (int i = 0; i < n; i++) {
            reverseArray(arr[i]);
        }
    }

    public static void trans_in_place(int arr[][], int n, int m) { // only applicable on square matrix
        for (int i = 0; i < m; i++) {
            for (int j = i; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }

    public static void reverseArray(int[] arr) { // reversing each row
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void printArray(int arr[][]) {
        for (int i = 0; i < arr.length; i++) { // row
            for (int j = 0; j < arr[i].length; j++) { // column
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
