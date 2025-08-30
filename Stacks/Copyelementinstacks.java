package Stacks;

import java.util.Stack;

import java.util.Scanner;

public class Copyelementinstacks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        // user input
        System.out.println("enter the number of element:");
        int n = sc.nextInt();
        System.out.println("enter the element:");

        while (st.size() < n) {
            int x = sc.nextInt();
            st.push(x);
            System.out.print(x + " ");
        }
        System.out.println();

        Stack<Integer> gt = new Stack<>();
        while (st.size() > 0) {
            gt.push(st.pop()); // pop=contain value + pop the element
            // int x = st.peek();
            // rt.push(x);
            // st.pop();
        }
        System.out.print(gt + " ");
        System.out.println();

        Stack<Integer> rt = new Stack<>();
        while (gt.size() > 0) {
            rt.push(gt.pop());
        }
        System.out.println(rt + " ");
        sc.close();
    }
}
