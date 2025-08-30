package CollectionInterfaces;

import java.util.*;

//map interface
public class MapInterface {
    public static void main(String[] args) {
        Map<Integer, String> mp = new HashMap<>();
        mp.put(3, "Aman"); // unorderlly
        mp.put(4, "priya");
        mp.put(1, "Alok");
        // mp.put(1,"Anya"); //over-rides
        mp.putIfAbsent(1, "Anya");
        System.out.println(mp);
        System.out.println(mp.get(1));
        System.out.println(mp.containsKey(2));
        System.out.println(mp.containsValue("Alok"));

        System.out.println(mp.entrySet());

        System.out.println(mp.keySet());

        System.out.println(mp.values());

        // iterating over keys in a map
        for (int i : mp.keySet()) {
            System.out.println(i);
        }

        // iterating over values in a map
        for (String i : mp.values()) {
            System.out.println(i);
        }

        // iterating over key , value mapping
        for (var i : mp.entrySet()) {
            System.out.println(i);
        }
    }
}
