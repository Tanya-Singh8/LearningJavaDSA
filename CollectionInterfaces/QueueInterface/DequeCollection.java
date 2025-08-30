package CollectionInterfaces.QueueInterface;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeCollection {
    static void DequeExample() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(1); // 1
        dq.addFirst(10);// 10 1
        dq.addLast(2);// 10 1 2
        dq.addLast(4);// 10 1 2 4
        System.out.println(dq);
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollLast());
        System.out.println(dq);
    }

    public static void main(String[] args) {
        DequeExample();
    }
}
