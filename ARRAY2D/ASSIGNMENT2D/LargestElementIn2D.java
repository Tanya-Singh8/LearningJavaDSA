package ARRAY2D.ASSIGNMENT2D;

import java.util.Scanner;

public class LargestElementIn2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter row");
        int row = sc.nextInt();
        System.out.println("enter cloumn");
        int column = sc.nextInt();
        int[][] res = new int[row][column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print("enter element[" + i + "][ " + j + " ]:");
                res[i][j] = sc.nextInt();
            }
        }
        sc.close();
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                if (res[i][j] > max) {
                    max = res[i][j];
                }
            }
        }
        System.out.print("largest element is: " + max + " ");
    }
}
