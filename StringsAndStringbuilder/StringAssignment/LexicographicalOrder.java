package StringsAndStringbuilder.StringAssignment;

public class LexicographicalOrder {
    public static void main(String[] args) {
        String str = "Tanya";
        String str2 = "Singh";
        int ans = str.compareTo(str2);
        if (ans < 0) {
            System.out.println(str + "comes before " + str2);
        } else if (ans > 0) {
            System.out.println(str + " comes after " + str2);
        } else {
            System.out.println(str + " and " + str2 + " are equal ");
        }
    }
}
