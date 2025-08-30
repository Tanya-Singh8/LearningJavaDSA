package StringsAndStringbuilder;

public class StringBuilderReverse {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("You will");
        StringBuilder ab = new StringBuilder("do it");
        System.out.println(sb);
        System.out.println(ab);
        System.out.println(sb.reverse());
        System.out.println(ab.reverse());
        System.out.println(sb.compareTo(ab));
        System.out.println(ab.compareTo(sb));
    }
}
