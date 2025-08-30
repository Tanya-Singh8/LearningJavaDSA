package OOPs;

class Overloading {

    public int sum(int a, int b) {
        return a + b;
    }

    public float sum(float a, float b) {
        return a + b;
    }

    public double sum(double a, double b) {
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Overloading o = new Overloading();
        System.out.println(o.sum(10, 20));
        System.out.println(o.sum(0.5f, 0.9f));
        System.out.println(o.sum(10.00, 20.001));

    }
}
