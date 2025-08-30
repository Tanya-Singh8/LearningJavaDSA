package StringsAndStringbuilder.StringAssignment;

import java.util.Scanner;

public class ReverseSecndhalf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.nextLine();
        sc.close();
        if (s.length() % 2 != 0) {
            System.out.println("The string must be of an even length.");
            return;
        }
        String firsthalf = (s.substring(0, s.length() / 2));
        String secondhalf = (s.substring(s.length() / 2));
        String reversedSecondHalf = new StringBuilder(secondhalf).reverse().toString();
        String result = firsthalf + reversedSecondHalf;
        System.out.println("Result: " + result);
    }
}
