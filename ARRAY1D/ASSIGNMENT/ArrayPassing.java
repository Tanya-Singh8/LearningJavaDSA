package ARRAY1D.ASSIGNMENT;
public class ArrayPassing {
    public static void main(String[] args) {
        int x=5;
        System.out.println(x);
        change(x);
        System.out.println(x);
    }
        public static void change(int x) {
            x=15;
           System.out.println( x);
        }   
}
