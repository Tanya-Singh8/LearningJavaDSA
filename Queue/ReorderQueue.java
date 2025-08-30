package Queue;

import java.util.*;

public class ReorderQueue {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        int n = q.size();
        System.out.println(q);
        for (int i = 1; i <= n / 2; i++) {
            st.push(q.remove()); // remaning queue ->5 6 7 8
        } // st-> 4 3 2 1

        while (st.size() > 0) {
            q.add(st.pop());
        } // q-> 5 6 7 8 4 3 2 1

        for (int i = 1; i <= n / 2; i++) {
            st.push(q.remove()); // remaning queue ->4 3 2 1
        } // st-> 8 7 6 5

        for (int i = 1; i <= n / 2; i++) {
            q.add(st.pop()); // phele st se remove then add in queue
            q.add(q.remove()); // front of queue will be remove and then added back
        }
        // 8 4 7 3 6 2 5 1

        // reverse the queue
        while (q.size() > 0) {
            st.push(q.remove());
        }

        while (st.size() > 0) {
            q.add(st.pop());
        }

        System.out.println(q);
    }
}
