package OOPs;

interface Animals {
    public void walk();
}

class Cat implements Animals {
    public void walk() {
        System.out.println("Walks on four legs");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Cat h1 = new Cat();
        h1.walk();
    }
}
