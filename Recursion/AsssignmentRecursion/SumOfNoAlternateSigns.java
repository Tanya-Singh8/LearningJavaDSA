package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class SumOfNoAlternateSigns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        System.out.println(sumAlternatesign(n));

    }

    static int sumAlternatesign(int n) {
        if (n == 0) {
            return 0;
        }
        if (n % 2 == 0) { // even
            return sumAlternatesign(n - 1) - n;
        }
        return sumAlternatesign(n - 1) + n; // odd
    }
}
