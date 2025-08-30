package OOPs;

abstract class Animal { // It's a concept
    abstract void walk();
}

class Horse extends Animal {
    public void walk() {
        System.out.println("Walks on four legs");
    }
}

class Chicken extends Animal {
    public void walk() {
        System.out.println("Walks on two legs");
    }
}

public class AbstractionConcept {
    public static void main(String[] args) {
        Horse h1 = new Horse();
        h1.walk();

        Chicken c1 = new Chicken();
        c1.walk();
    }
}
