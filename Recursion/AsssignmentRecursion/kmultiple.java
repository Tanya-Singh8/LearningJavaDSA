package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class kmultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        sc.close();
        printmultiple(n, k);
    }

    static void printmultiple(int n, int k) {
        // base case
        if (k == 1) {
            System.out.println(n);
            return;
        }
        // recursive work
        printmultiple(n, k - 1); // 5 10 15
        // self work
        System.out.println(n * k);
    }
}
