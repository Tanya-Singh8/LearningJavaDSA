package HashMap;

import java.util.*;

public class ItineraryTickets {
    public static String GetStart(HashMap<String, String> tick) {
        HashMap<String, String> revMap = new HashMap<>();
        for (String key : tick.keySet()) {
            revMap.put(tick.get(key), key);
        }

        for (String key : tick.keySet()) {
            if (!revMap.containsKey(key)) {
                return key;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        HashMap<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");
        String Start = GetStart(tickets);

        while (tickets.containsKey(Start)) {
            System.out.print(Start + "->");
            Start = tickets.get(Start);
        }
        System.out.println(Start);
    }
}
