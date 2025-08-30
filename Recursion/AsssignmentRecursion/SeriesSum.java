package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class SeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        System.out.println(seriesSum(n));
    }

    static int seriesSum(int n) {
        // base case
        if (n == 0) {
            return 0;
        }
        // recursive //self work
        return seriesSum(n - 1) + n;
    }
}
