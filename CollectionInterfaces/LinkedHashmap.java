package CollectionInterfaces;

import java.util.*;

//map interface
public class LinkedHashmap {
    public static void main(String[] args) {
        Map<Integer, String> mp = new LinkedHashMap<>();
        mp.put(3, "Aman"); // orderd as entred
        mp.put(4, "priya");
        mp.put(1, "Alok");
        System.out.println(mp);
    }
}
