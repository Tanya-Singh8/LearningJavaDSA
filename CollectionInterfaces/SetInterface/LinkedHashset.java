package CollectionInterfaces.SetInterface;

import java.util.LinkedHashSet;

public class LinkedHashset {
    static void linkedhashexample() {
        LinkedHashSet<Integer> st = new LinkedHashSet<>(); // ordered preserved //contain unique ele
        st.add(1);
        st.add(2);
        st.add(3);
        st.add(4);
        st.add(48);
        st.add(10);
        st.add(80); // will processed the element as it is entered
        System.out.println(st);
    }

    public static void main(String[] args) {
        linkedhashexample();
    }
}
