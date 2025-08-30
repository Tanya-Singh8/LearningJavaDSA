package StringsAndStringbuilder;

import java.util.*;

public class stringBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String str = "Tanya Singh";
        // System.out.println(str);

        String s = sc.nextLine();
        System.out.println(s);
        sc.close();

        String str = "Hello";
        String str2 = "Dmllo";
        System.out.println(str.length());
        System.out.println(str.charAt(0));// print the char

        int idx = str.indexOf('o');// print the index
        System.out.println(idx);

        System.out.println(str.compareTo(str2)); // str>gtr lexographically

        String strr = "Nikki Singh";
        System.out.println(strr.contains("ikki"));
        System.out.println(strr.startsWith("Nikk"));
        System.out.println(strr.endsWith("gh"));

    }
}
