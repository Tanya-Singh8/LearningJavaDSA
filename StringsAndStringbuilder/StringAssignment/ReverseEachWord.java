package StringsAndStringbuilder.StringAssignment;

public class ReverseEachWord {
    public static void main(String[] args) {
        String str = "I am a Software Developer";
        String ans = "";
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            } else {
                sb.reverse();
                ans += sb;
                ans += " ";
                // sb.delete(0, sb.length()); or
                sb = new StringBuilder("");
            }
        }
        sb.reverse();
        ans += sb;
        System.out.print(ans);
    }
}
