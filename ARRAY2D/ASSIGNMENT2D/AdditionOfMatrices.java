package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class AdditionOfMatrices {
    public static void main(String[] args) {
        int[][] matrices1 = new int[3][3];
        int[][] matrices2 = new int[3][3];
        int[][] resultmatrices = new int[3][3];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter element for matrix1 3X3");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrices1[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter element for matrix2 3X3");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrices2[i][j] = sc.nextInt();
            }
        }
        sc.close();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                resultmatrices[i][j] = matrices1[i][j] + matrices2[i][j];
            }
        }
        System.out.println("Addition result is");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(resultmatrices[i][j] + " ");
            }
            System.out.println();
        }
    }
}
