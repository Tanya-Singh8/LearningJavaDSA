package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class ReversePrintingNatu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.close();
        int n = sc.nextInt();
        reverseprint(n);
    }

    static void reverseprint(int n) {
        if (n == 1) { // base case
            System.out.println(n);
            return;
        }
        System.out.println(n); // self work
        reverseprint(n - 1); // recursion
    }
}
