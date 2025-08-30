package Recursion.AsssignmentRecursion;

import java.util.*;

public class PrintAllNatural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        printallnatural(n);
    }

    static void printallnatural(int n) {
        if (n == 1) { // base case
            System.out.println(n);
            return;
        }
        printallnatural(n - 1); // 1,2,3,4.....n-1
        System.out.println(n); // n self work
    }

}
