package CollectionInterfaces.ListInterface;

import java.util.*;

public class StackCollection {
    static void StackExample() {
        Stack<String> st = new Stack<>();
        st.push("Ananya");
        st.push("Singh");
        st.push("Tanya");
        st.push("Singh");
        st.push("Tripti");
        st.push("Singh");
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.size());
        System.out.println(st.empty());

    }

    public static void main(String[] args) {
        StackExample();
    }
}
