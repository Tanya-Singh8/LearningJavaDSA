package ARRAY1D;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int flag = 1;
        int arr[] = { 1, 5, 6, 7, 8, 2 };
        System.out.println("Enter the number for the Search");
        int x = sc.nextInt();
        sc.close();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                flag = -1;
                break;
            }
        }
        if (flag == 1) {
            System.out.println("Element not Found");
        } else {
            System.out.println("Element found");
        }
    }
}
