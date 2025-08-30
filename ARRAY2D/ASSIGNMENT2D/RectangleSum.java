package ARRAY2D.ASSIGNMENT2D;

public class RectangleSum {
    public static void main(String[] args) {
        int[][] matrix = { { 10, 2, 0, 3 },
                { 4, 5, 1, 2 },
                { 1, -1, 0, 0 },
                { -4, -4, 6, 0 } };
        int r1 = 1, c1 = 1;
        int r2 = 3, c2 = 3;
        int sum = 0;
        for (int i = Math.min(r1, r2); i <= Math.max(r1, r2); ++i) {
            for (int j = Math.min(c1, c2); j <= Math.max(c1, c2); ++j) {
                sum += matrix[i][j];
            }
        }
        System.out.println(sum);
    }
}
