package CollectionInterfaces.ListInterface;

import java.util.ArrayList;

public class ArraylistCollec {
    static void ArrayListExample() {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        System.out.println(l); // 1 2 3 4
        System.out.println(l.get(1)); // 0-based indexing 1->2 val
        l.set(2, 10);
        System.out.println(l); // 1,2,10,4
        System.out.println(l.contains(20));
    }

    public static void main(String[] args) {
        ArrayListExample();
    }
}
