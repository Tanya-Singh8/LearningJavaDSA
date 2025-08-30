package Stacks;

import java.util.Stack;

public class Basicofstacks {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(20);
        st.push(10);
        st.push(80);
        st.push(100);
        System.out.println(st.peek());
        System.out.println(st);
        System.out.println(st.pop());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println("size is:" + st.size());

        while (st.size() > 1) { // To peek first element
            st.pop();
        }

        System.out.println(st.peek());
    }
}
