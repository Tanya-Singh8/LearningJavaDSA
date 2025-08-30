package StringsAndStringbuilder.StringAssignment;

public class ToggleInString {
    public static void main(String[] args) {
        String str = "PhYSiCS";

        // StringBuilder sb = new StringBuilder(str);

        for (int i = 0; i < str.length(); i++) {
            boolean flag = true; // true->capital
            char ch = str.charAt(i);
            if (ch == ' ')
                continue;
            int asci = (int) ch;
            if (asci >= 97) {
                flag = false; // false->small
            }
            if (flag == true) {
                asci += 32;
                char dh = (char) asci; // a
                // tanya ta + N + ya
                str = str.substring(0, i) + dh + str.substring(i + 1);
            } else {
                asci -= 32;
                char dh = (char) asci;
                str = str.substring(0, i) + dh + str.substring(i + 1);
            }
        }
        System.out.println(str);
    }
}
