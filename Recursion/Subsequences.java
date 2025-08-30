package Recursion;

import java.util.ArrayList;

public class Subsequences {
    public static void main(String[] args) {
        ArrayList<String> ans = SSQ("abc");
        for (String ss : ans) {
            System.out.println(ss);
        }

    }

    static ArrayList<String> SSQ(String s) {
        ArrayList<String> ans = new ArrayList<>();

        if (s.length() == 0) {
            ans.add("");
            return ans;
        }
        char currentChar = s.charAt(0); // a
        ArrayList<String> smallAns = SSQ(s.substring(1)); // ["bc","b","c"," "]

        // smallAns=["bc","b","c"," "]
        // ans=["bc","abc","b","ab","c","ac","","a"]
        for (String ss : smallAns) {
            ans.add(ss);
            ans.add(currentChar + ss);
        }
        return ans;
    }
}
