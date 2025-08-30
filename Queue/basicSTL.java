package Queue;

import java.util.*;
import java.util.LinkedList;

public class basicSTL {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        System.out.println(q);
        q.remove(); // front remove
        System.out.println(q);
        q.poll();
        System.out.println(q);
        System.out.println(q.size());
        q.poll();
        System.out.println(q);
        System.out.println(q.element());
        System.out.println(q.peek());

    }
}
