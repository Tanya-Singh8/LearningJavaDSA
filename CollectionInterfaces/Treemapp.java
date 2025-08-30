package CollectionInterfaces;

import java.util.*;

//map interface
public class Treemapp {
    public static void main(String[] args) {
        TreeMap<Integer, String> mp = new TreeMap<>();
        mp.put(3, "Aman"); // sorted key ke hisab se
        mp.put(4, "priya");
        mp.put(1, "Alok");
        System.out.println(mp);
    }
}
