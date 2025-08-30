package CollectionInterfaces.SetInterface;

import java.util.*;

public class TreeSetColl {
    static void TreeSetExample() {
        TreeSet<Integer> ts = new TreeSet<>(); // sorted order
        ts.add(1);
        ts.add(2);
        ts.add(3);
        ts.add(4);
        ts.add(48);
        ts.add(10);
        ts.add(80);
        System.out.println(ts);
    }

    public static void main(String[] args) {
        TreeSetExample();
    }
}
