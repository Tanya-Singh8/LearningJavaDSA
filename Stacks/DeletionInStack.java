package Stacks;

import java.util.Stack;

public class DeletionInStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> rt = new Stack<>();
        st.push(20);
        st.push(40);
        st.push(10);
        st.push(80);
        st.push(100);

        int pos = 3;
        while (st.size() > pos) {
            rt.push(st.pop());
        }
        st.pop();
        while (rt.size() > 0) {
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
