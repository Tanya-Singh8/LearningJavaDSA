package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class MultiplicationOfMatrices {
    public static void main(String[] args) { // Taking Input
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter row and column of first matrix");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int matrix1[][] = new int[r1][c1];
        System.err.println("Enter matrix value");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }
        System.err.println("Enter row and column of second matrix");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int matrix2[][] = new int[r2][c2];
        System.err.println("Enter matrix value");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
        sc.close();
        mul_2d(matrix1, r1, c1, matrix2, r2, c2);

    }

    public static void mul_2d(int a[][], int r1, int c1, int[][] b, int r2, int c2) { // Multiplying Matrices
        if (c1 != r2) {
            System.out.println("Multiplication not  possible");
        }
        int mul[][] = new int[r1][c2];
        for (int i = 0; i < r1; i++) { // row number
            for (int j = 0; j < c2; j++) { // column number
                for (int k = 0; k < c1; k++) {
                    // mul[i][j]=a[i][0]*b[0][j]+a[i][1]*b[1][j]+a[i][2]*b[2][j]
                    mul[i][j] += a[i][k] * b[k][j];
                }
            }
            System.out.println();
        }
        printArray(mul);

    }

    public static void printArray(int arr[][]) { // Printing Multiplication
        for (int i = 0; i < arr.length; i++) { // row
            for (int j = 0; j < arr[i].length; j++) { // column
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
