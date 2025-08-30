package Recursion;

import java.util.Scanner;

public class GCDIteraAndRecurApproch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.close();
        System.out.println((IGCD(a, b)));
        System.out.println((iGCD(a, b)));
        System.out.println((GCD(a, b)));

    }

    static int IGCD(int x, int y) { // brute forxe
        int m = Math.min(x, y);
        for (int i = m; i >= 1; i--) {
            if (x % i == 0 && y % i == 0) {
                return i;
            }
        }
        return 0;
    }

    static int iGCD(int x, int y) { // long devision
        while (x % y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }
        return y;
    }

    static int GCD(int x, int y) { // Euclids algorithm
        if (y == 0) {
            return x;
        }
        return GCD(y, x % y);
    }
}
