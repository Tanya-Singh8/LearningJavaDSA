package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int m = sod(n);
        System.out.println(m);
    }

    static int sod(int n) {
        // base case
        if (n >= 0 && n <= 9) {
            return n;
        }
        // recursion //self work
        return sod(n / 10) + n % 10;
    }
}
