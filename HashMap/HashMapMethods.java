package HashMap;

import java.util.*;

public class HashMapMethods {
    static void HMmethod() {
        Map<String, Integer> mp = new HashMap<>();
        // Syntax
        mp.put("Akash", 21);
        mp.put("Ananya", 03);
        mp.put("Tanya", 28);
        mp.put("Tripti", 29);
        mp.put("yshika", 10);

        // Getting value of a key from the hashmap
        System.out.println(mp.get("yshika")); // 10
        System.out.println(mp.get("harry")); // null

        // changing/updating value of a key int the hashmap
        mp.put("Akash", 25); // Akash->25
        System.out.println(mp.get("Akash"));

        // Removing a pair from the hashmap
        System.out.println(mp.remove("Akash")); // 25
        System.out.println(mp.remove("Nain")); // null

        // checking if a key is in the hashmap
        System.out.println(mp.containsKey("Akash")); // false
        System.out.println(mp.containsKey("yshika"));// true

        // Adding a new entry only if the new key doesn't exist alredy
        if (!mp.containsKey("yshika"))
            mp.put("yshika", 30); // this will not enter
        mp.putIfAbsent("yash", 30); // will enter

        // get all the keys in the hashmap
        System.out.println(mp.keySet());

        // get all the values in the hashmap
        System.out.println(mp.values());

        // get all entries in the hashmap
        System.out.println(mp.entrySet());

        // traversing all entries of the hashmap-multiple methods

        for (String key : mp.keySet()) {
            System.out.printf("Age of %s is %d\n", key, mp.get(key));
        }

        System.out.println();

        for (Map.Entry<String, Integer> e : mp.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }

        System.out.println();

        for (var e : mp.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }

    }

    public static void main(String[] args) {
        HMmethod();
    }
}
