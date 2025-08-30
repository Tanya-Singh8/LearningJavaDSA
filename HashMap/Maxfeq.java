package HashMap;

import java.util.*;

public class Maxfeq {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 1, 1, 3, 4 };
        Map<Integer, Integer> mp = new HashMap<>();
        for (int ele : arr) {
            if (!mp.containsKey(ele)) {
                mp.put(ele, 1);
            } else {
                mp.put(ele, mp.get(ele) + 1);
            }
        }
        System.out.println(mp);

        int maxfr = -1;
        int anskey = -1;
        for (var e : mp.entrySet()) {
            if (e.getValue() > maxfr) {
                maxfr = e.getValue();
                anskey = e.getKey();
            }
        }

        System.out.printf("%d has max freq %d", anskey, maxfr);
    }
}
