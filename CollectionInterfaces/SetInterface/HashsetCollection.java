package CollectionInterfaces.SetInterface;

import java.util.*;

public class HashsetCollection {
    public static void Hashsetxample() {
        HashSet<Integer> st = new HashSet<>(); // unordered //contain unique ele
        st.add(1);
        st.add(2);
        st.add(3);
        st.add(4);
        st.add(48);
        st.add(10);
        st.add(80); // it will be processed unorderly ,does not matter the order you have enter the
                    // element
        System.out.println(st);
        st.add(1); // internal hashing prevents dublicate element
        st.add(1);
        System.out.println(st); // it will still contain 1 2 3
        st.remove(2);
        System.out.println(st.contains(5));
        System.out.println(st);
        System.out.println(st.size());

    }

    public static void main(String[] args) {
        Hashsetxample();
    }
}
