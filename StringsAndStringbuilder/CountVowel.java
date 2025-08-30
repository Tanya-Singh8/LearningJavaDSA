package StringsAndStringbuilder;

import java.util.Scanner;

public class CountVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String :");
        String s = sc.nextLine();
        sc.close();
        int n = s.length();
        System.out.println("Length is : " + n);
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (isVowel(ch))
                count++;
        }
        System.out.println("Number of vowels: " + " " + count++);
    }

    public static boolean isVowel(char ch) {
        if (ch == 'a' || ch == 'A')
            return true;
        if (ch == 'e' || ch == 'E')
            return true;
        if (ch == 'i' || ch == 'I')
            return true;
        if (ch == 'o' || ch == 'O')
            return true;
        if (ch == 'u' || ch == 'U')
            return true;
        return false;
    }
}
