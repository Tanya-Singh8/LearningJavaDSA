package Recursion.AsssignmentRecursion;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int m = factorialfun(n);
        System.out.println(m);

    }

    static int factorialfun(int n) {
        if (n == 0) { /// base case
            return 1;
        }
        int smallAns = factorialfun(n - 1); // recursive work

        int ans = n * smallAns; // self work

        return ans; // return n*factorialfun(n-1)
    }
}
