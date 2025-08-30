package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class AlternatePpowerQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        sc.close();
        int m = pow(p, q);
        System.out.println(m + " ");
    }

    static int pow(int p, int q) {
        if (q == 0) {
            return 1;
        }
        int smallpow = pow(p, q / 2);

        if (q % 2 == 0) {
            return smallpow * smallpow;
        }

        return p * smallpow * smallpow;

    }
}
