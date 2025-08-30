package HashMap;

import java.util.HashMap;

public class Anagarm {
    static HashMap<Character, Integer> makefrqMap(String str) {

        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            if (!mp.containsKey(ch)) {
                mp.put(ch, 1);
            } else {
                int currfrq = mp.get(ch);
                mp.put(ch, currfrq + 1);
            }
        }
        return mp;
    }

    public boolean isAnagram1(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> mp1 = makefrqMap(s);
        HashMap<Character, Integer> mp2 = makefrqMap(t);
        return mp1.equals(mp2);
    }

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> mp1 = makefrqMap(s);
        for (int i = 0; i < t.length(); i++) {
            Character ch = t.charAt(i);
            if (!mp1.containsKey(ch))
                return false;
            int currfrq = mp1.get(ch);
            mp1.put(ch, currfrq - 1);
        }

        for (Integer i : mp1.values()) {
            if (i != 0)
                return false;
        }
        return true;
    }
}
