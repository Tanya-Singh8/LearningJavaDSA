package CollectionInterfaces.QueueInterface;

import java.util.*;

public class PriorityQueueCollection {
    static void PriorityQueueExample() {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // by default min PQ
        pq.add(10);
        pq.add(1);
        pq.add(11);
        pq.add(8);
        System.out.println(pq.peek()); // 1->smallest element will have highest priority
        System.out.println(pq); // topmost smallest ele will be processed fisrt
        System.out.println(pq.poll()); // 1
        System.out.println(pq);
        System.out.println(pq.peek()); // 8
    }

    static void PqmaxExample() {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder()); // Max PQ
        pq.add(10);
        pq.add(1);
        pq.add(11);
        pq.add(8);
        System.out.println(pq.peek()); // 11->smallest element will have highest priority
        System.out.println(pq); // topmost largest ele will be processed fisrt
        System.out.println(pq.poll()); // 11
        System.out.println(pq);
        System.out.println(pq.peek()); // 10
    }

    public static void main(String[] args) {
        // PriorityQueueExample();
        PqmaxExample();
    }
}
