package Recursion;

import java.util.Scanner;

public class CheckStringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
        System.out.println(isPalindrome(s, 0, s.length() - 1));
        String rev = reverse(s, 0);
        if (rev.equals(s)) {
            System.out.println(s + " " + "is palindrome");
        } else {
            System.out.println(s + " " + " is not palindrome");
        }
    }

    static String reverse(String s, int idx) { // checking using reverse function
        if (idx == s.length()) {
            return "";
        }
        String smallAns = reverse(s, idx + 1);
        return smallAns + s.charAt(idx);
    }

    static boolean isPalindrome(String s, int l, int r) { // making new function
        if (l >= r) {
            return true;
        }
        return (s.charAt(l) == s.charAt(r) && isPalindrome(s, l + 1, r - 1));
    }
}
