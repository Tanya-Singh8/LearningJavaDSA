package CollectionInterfaces.ListInterface;

import java.util.LinkedList;

public class LinkedListCollec {
    static void LinkedListExample() {
        LinkedList<Integer> l = new LinkedList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        System.out.println(l);
        System.out.println(l.get(1));
        l.set(2, 10);
        System.out.println(l);
        System.out.println(l.contains(20));
    }

    public static void main(String[] args) {
        LinkedListExample();
    }
}
