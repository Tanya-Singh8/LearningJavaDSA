package OOPs;

// We can overload main() method.
// JVM calls main() method which receives string array as arguments only.

public class MainFunctionOverloading {
    public static void main(String[] args) {

        System.out.println("String array version...");
        main(8);
        main("Tanya");

    }

    public static void main(String args) {

        System.out.println("String version...");

    }

    public static void main(int args) {

        System.out.println("int version...");

    }
}
