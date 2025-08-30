package ARRAY1D;

import java.util.Scanner;

public class FrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter n");
        n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter element");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] freq = makefrequencyAarray(arr);

        System.out.println("enter the number of querries ");
        int q = sc.nextInt();

        while (q > 0) {
            System.out.print("enter  number to be searched ");
            int x = sc.nextInt();
            if (freq[x] > 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
            q--;
        }
        sc.close();

    }

    public static int[] makefrequencyAarray(int[] arr) {
        int[] freq = new int[100005];
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        return freq;
    }

}
