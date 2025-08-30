package CollectionInterfaces.QueueInterface;

import java.util.LinkedList;

public class QueueCollection {
    static void QueueExample() {
        LinkedList<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        System.out.println(q.peek()); // 1
        System.out.println(q.poll()); // 1 ->remove
        System.out.println(q.peek()); // 2
        System.out.println(q);
        System.out.println(q.isEmpty());
        System.out.println(q.size());

    }

    public static void main(String[] args) {
        QueueExample();
    }
}
