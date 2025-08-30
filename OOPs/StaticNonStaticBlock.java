package OOPs;

public class StaticNonStaticBlock {

    // It is executed only once, when the class is loaded into memory, even before
    // the main method runs.
    static {
        System.out.println("1st static block...");
    }
    static {
        System.out.println("2nd static block...");
    }
    static {
        System.out.println("3rd static block...");
    }

    // A non-static block is also called an instance initialization block.
    // It is executed every time an object is created, just before the constructor.
    {
        System.out.println("1st non-static block...");
    }
    {
        System.out.println("2nd non-static block...");
    }
    {
        System.out.println("3rd non-static block...");
    }

    StaticNonStaticBlock() {
        System.out.println("Inside constructor...");
    }

    void avoid() {
        System.out.println("");
    }

    public static void main(String[] args) {
        System.out.println("Inside main...");
        StaticNonStaticBlock s1 = new StaticNonStaticBlock();
        s1.avoid();
        StaticNonStaticBlock s2 = new StaticNonStaticBlock();
        s2.avoid();

    }
}

// O/P:
// 1st static block...
// 2nd static block...
// 3rd static block...
// Inside main...
// 1st non-static block...
// 2nd non-static block...
// 3rd non-static block...
// Inside constructor...

// 1st non-static block...
// 2nd non-static block...
// 3rd non-static block...
// Inside constructor...