package Queue;

import java.util.*;

public class RotateKEle {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(7);
        q.add(8);
        int k = 3;
        Stack<Integer> st = new Stack<>();

        // Remove first k elements and push onto stack
        for (int i = 0; i < k; i++) {
            st.push(q.remove());
        }

        System.out.println("Stack after pushing first k elements: " + st); // [1, 2, 3]

        // Rotate the remaining elements in the queue
        int remaining = q.size();
        for (int i = 0; i < remaining; i++) {
            q.add(q.remove()); // Rotate
        }

        System.out.println("Queue after rotating remaining elements: " + q); // [4, 5,7,8]
    }

}
