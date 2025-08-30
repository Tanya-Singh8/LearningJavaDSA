package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int m = fibonaccifun(n);
        System.out.println(m);
    }

    static int fibonaccifun(int n) {
        // base case
        if (n == 1 || n == 0) {
            return n;
        }
        return fibonaccifun(n - 1) + fibonaccifun(n - 2);
    }
}
