package Stacks.CoversionEvaluation;

import java.util.Stack;

public class Infix { // Infix Evaluation
    public static void main(String[] args) {
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        String str = "9-5+3*4/6";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int asccii = (int) ch;
            if (asccii >= 48 && asccii <= 57)
                val.push(asccii - 48);
            else if (op.size() == 0)
                op.push(ch);
            else {
                if (ch == '-' || ch == '+') {
                    int val2 = val.pop();
                    int val1 = val.pop();
                    if (op.peek() == '+')
                        val.push(val1 + val2);
                    if (op.peek() == '-')
                        val.push(val1 - val2);
                    if (op.peek() == '*')
                        val.push(val1 * val2);
                    if (op.peek() == '/')
                        val.push(val1 / val2);
                    op.pop();
                    op.push(ch);
                }
                if (ch == '*' || ch == '/') {
                    if (op.peek() == '*' || op.peek() == '/') {
                        int val2 = val.pop();
                        int val1 = val.pop();
                        if (op.peek() == '*')
                            val.push(val1 * val2);
                        if (op.peek() == '/')
                            val.push(val1 / val2);
                        op.pop();
                        op.push(ch);
                    } else
                        op.push(ch);
                }
            }
        }
        while (val.size() > 1) {
            int val2 = val.pop();
            int val1 = val.pop();
            if (op.peek() == '+')
                val.push(val1 + val2);
            if (op.peek() == '-')
                val.push(val1 - val2);
            if (op.peek() == '*')
                val.push(val1 * val2);
            if (op.peek() == '/')
                val.push(val1 / val2);
            op.pop();
        }
        System.out.println(val.peek() + " ");
    }
}
