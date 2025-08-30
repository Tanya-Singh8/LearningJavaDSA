package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class PpowerQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        sc.close();
        int res = power(p, q);
        System.out.println(res);
    }

    static int power(int p, int q) {
        // base case
        if (q == 0) {
            return 1;
        }
        // recursion //self work
        return power(p, (q - 1)) * p;
    }
}
