package Recursion;

public class Subset {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        int subset[] = new int[arr.length];
        gensubset(arr, arr.length, 0, subset, 0);
    }

    static void gensubset(int[] arr, int n, int idx, int[] subset, int subsetsize) {
        if (idx == n) {
            System.out.print("{");
            for (int i = 0; i < subsetsize; i++) {
                System.out.print(subset[i] + " ");
            }
            System.err.println("}");
            return;
        }
        subset[subsetsize] = arr[idx];// include
        gensubset(arr, n, idx + 1, subset, subsetsize + 1);

        gensubset(arr, n, idx + 1, subset, subsetsize);// exclude
    }
}
