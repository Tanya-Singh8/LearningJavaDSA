package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class TransposeInPlace {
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
        trans_in_place(matrix, r, c);
        sc.close();
    }

    public static void trans_in_place(int arr[][], int n, int m) { // only applicable on square matrix
        for (int i = 0; i < m; i++) {
            for (int j = i; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        printArray(arr);
    }

    public static void printArray(int arr[][]) { // printing Array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

}
