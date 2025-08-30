package StringsAndStringbuilder;

import java.util.Scanner;

public class StringInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str);

        // input stringbuilder
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println(sb);
        sb.setCharAt(0, 'a');
        sb.setCharAt(4, 'a');
        System.out.println(sb);
        sc.close();
    }
}
