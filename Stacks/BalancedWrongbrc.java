package Stacks;

import java.util.*;

public class BalancedWrongbrc {
    public static int isBalanced(String str) {
        Stack<Character> st = new Stack<>();
        int n = str.length();

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                st.push(ch);
            } else {
                if (st.size() != 0 && st.peek() == '(')
                    st.pop();
                else
                    st.push(ch);
            }
        }
        return st.size();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str);
        System.out.println("No of brackets which is required to make it balanced :" + isBalanced(str));
        sc.close();
    }
}
