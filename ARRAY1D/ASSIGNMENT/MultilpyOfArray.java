package ARRAY1D.ASSIGNMENT;

public class MultilpyOfArray {
  public static void main(String[] args) {
    int[][] a = { { 11, 33, 42 }, { 41, 39, 60 }, { 8, 5, 9 } };
    int[][] b = { { 9, 30, 14 }, { 7, 23, 0 }, { 18, 5, 19 } };
    int m = a.length;
    int n = b[0].length;
    int[][] res = new int[m][n];
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        res[i][j] = a[i][j] * b[i][j];
        System.out.print(res[i][j] + " ");
      }
      System.out.println();
    }
  }
}
