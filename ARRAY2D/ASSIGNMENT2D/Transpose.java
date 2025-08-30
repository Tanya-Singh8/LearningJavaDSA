package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class Transpose {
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
        findtranspose(matrix, r, c);
    }

    public static void findtranspose(int arr[][], int n, int m) { // findingtranspose
        int tran[][] = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                tran[i][j] = arr[j][i];
            }
        }
        printArray(tran);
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
