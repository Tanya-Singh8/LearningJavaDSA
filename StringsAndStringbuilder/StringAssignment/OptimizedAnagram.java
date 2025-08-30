package StringsAndStringbuilder.StringAssignment;

import java.util.Scanner;

public class OptimizedAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  first string: ");
        String str = sc.nextLine();
        System.out.print("Enter  second string: ");
        String str2 = sc.nextLine();
        sc.close();
        boolean ans = areAnagrams(str, str2);
        System.out.println(ans);
    }

    public static boolean areAnagrams(String n1, String n2) {
        if (n1.length() != n2.length()) {
            return false;
        }
        int freq[] = new int[26];
        int indexA = 0;
        int indexB = 0;
        int len = n1.length();
        while (indexA < len && indexB < len) {
            char charA = n1.charAt(indexA);
            int freqIndexA = charA - 97;
            freq[freqIndexA] += 1;

            char charB = n1.charAt(indexB);
            int freqIndexB = charB - 97;
            freq[freqIndexB] -= 1;
            indexA++;
            indexB++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }
        return true;

    }
}
