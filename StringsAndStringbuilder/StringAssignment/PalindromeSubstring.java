package StringsAndStringbuilder.StringAssignment;

public class PalindromeSubstring {
    public static void main(String[] args) {
        String str = "abbd";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                if (isPalindrome(str.substring(i, j)) == true) {
                    System.out.print(str.substring(i, j) + " ");
                    count++;
                }
            }
        }
        System.out.println("\nThe number of plaindromic substring are " + count);

        // StringBuilder gtr = new StringBuilder(str); //checking palindrome using
        // stringbuilder
        // gtr.reverse();
        // String s = gtr + " ";
        // if (str.equals(s)) {
        // System.out.println("Palindrome");
        // } else {
        // System.out.println(" not Palindrome");
        // }
    }

    public static boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
