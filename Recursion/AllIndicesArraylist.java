package Recursion;

import java.util.ArrayList;

public class AllIndicesArraylist {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 1, 3 };
        int target = 3;
        int n = arr.length;
        ArrayList<Integer> ans = allIndices(arr, n, target, 0);
        for (Integer i : ans) {
            System.out.println(i);
        }

    }

    static ArrayList<Integer> allIndices(int[] arr, int n, int target, int idx) {
        // base case
        if (idx >= n) {
            return new ArrayList<Integer>(); // empty arraylist
        }
        // self work
        ArrayList<Integer> ans = new ArrayList<>();

        if (arr[idx] == target) {
            ans.add(idx);
        }
        // recursive work
        ArrayList<Integer> smallans = allIndices(arr, n, target, idx + 1);
        ans.addAll(smallans);

        return ans;
    }
}
