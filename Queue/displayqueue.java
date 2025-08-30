package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class displayqueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        // rear-> 4 5 6 7 8 ->front
        Queue<Integer> helper = new ArrayDeque<>();
        while (q.size() > 0) {
            System.out.print(q.peek() + " ");
            helper.add(q.poll());
        }

        while (helper.size() > 0) {
            q.add(helper.poll());
        }
    }
}
