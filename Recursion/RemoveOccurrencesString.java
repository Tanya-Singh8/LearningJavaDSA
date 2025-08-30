package Recursion;

import java.util.Scanner;

public class RemoveOccurrencesString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
        System.out.println(removeA(s, 0));
        System.out.println(removeAUsingSubstring(s));
    }

    static String removeA(String s, int idx) { // method one
        // base case
        if (idx == s.length()) {
            return "";
        }

        // recursive work
        String smallAns = removeA(s, idx + 1);

        char currentChar = s.charAt(idx);

        // self work
        if (currentChar != 'a') {
            return currentChar + smallAns;
        } else {
            return smallAns;
        }
    }

    static String removeAUsingSubstring(String s) { // method two
        // base case
        if (s.length() == 0) {
            return "";
        }

        // recursive work
        String smallAns = removeAUsingSubstring(s.substring(1));

        char currentChar = s.charAt(0);

        // self work
        if (currentChar != 'a') {
            return currentChar + smallAns;
        } else {
            return smallAns;
        }
    }

}
