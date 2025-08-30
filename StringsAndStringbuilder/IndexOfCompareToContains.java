package StringsAndStringbuilder;

public class IndexOfCompareToContains {
    public static void main(String[] args) {
        String str = "Be Positive";
        System.out.println(str.indexOf('a'));
        System.out.println(str.indexOf('e'));
        System.out.println(str.indexOf('\0'));
        System.out.println(str.lastIndexOf('e'));
        System.out.println(str.lastIndexOf('s'));
        System.out.println();

        String a = "abc";
        String b = "zyx";
        System.out.println(a.compareTo(b));
        String c = "abc";
        String d = "abcff";
        System.out.println(c.compareTo(d));
        String x = "abc";
        String y = "aei";
        System.out.println(x.compareTo(y));
        System.out.println();

        String t = "We can do it";
        System.out.println(t.contains("do"));
        System.out.println(t.contains("an"));
        System.out.println(t.startsWith("We"));
        System.out.println(t.startsWith("we"));
        System.out.println(t.endsWith("it"));
    }
}
