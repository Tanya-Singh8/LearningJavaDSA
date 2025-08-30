package StringsAndStringbuilder.StringAssignment;

import java.util.*;

public class AnagramChecker {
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
        char charA[] = n1.toCharArray();
        char charB[] = n2.toCharArray();
        Arrays.sort(charA);
        Arrays.sort(charB);
        int indexA = 0;
        int indexB = 0;
        int len = charA.length;
        while (indexA < len && indexB < len) {
            if (charA[indexA] != charB[indexB]) {
                return false;
            }
            indexA++;
            indexB++;
        }
        return true;
    }
}
