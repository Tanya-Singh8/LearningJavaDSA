package Stacks;

import java.util.Stack;

public class insertionInStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(20);
        st.push(10);
        st.push(80);
        st.push(100);
        System.out.println(st);
        Stack<Integer> rt = new Stack<>();
        int x = 7;
        int pos = 0;
        while (st.size() > pos) {
            rt.push(st.pop());
        }
        st.push(x);

        while (rt.size() > 0) {
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
