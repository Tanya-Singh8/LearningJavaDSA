package ARRAY2D.ASSIGNMENT2D;

public class MaximumSumOfRows {
    public static void main(String[] args) {
        int[][] a = { { -1, 12, 4 },
                { 2, 15, 0 },
                { -9, 0, 9 } };
        int summax = Integer.MIN_VALUE;
        int maxrow = 0;
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = 0; j < a[0].length; j++) {
                sum += a[i][j];
                if (sum > summax) {
                    summax = sum;
                    maxrow = i + 1;
                }
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("maxrow is " + maxrow + " ");
    }
}
