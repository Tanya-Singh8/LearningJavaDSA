package OOPs;

class Insect {
    public void fly() {
        System.out.println("Insects are flying");
    }

    public void eats() {
        System.out.println("Insects are eating");
    }
}

class Butterfly extends Insect {
    @Override
    public void fly() {
        System.out.println("Butterflies are flying");
    }

    @Override
    public void eats() {
        System.out.println("Butterflies are eating");
    }
}

class Moth extends Insect {
    @Override
    public void fly() {
        System.out.println("moths are flying");
    }

    @Override
    public void eats() {
        System.out.println("moths are eating");
    }

}

class Forest {
    // True Polymorphism
    public void allowAnimal(Insect in) {
        in.eats();
        in.fly();
        System.out.println();
    }
}

public class TruePolymorphismOverriding {
    public static void main(String[] args) {
        Insect i = new Insect();
        Butterfly b = new Butterfly();
        Moth m = new Moth();

        Forest f = new Forest();

        f.allowAnimal(i);
        f.allowAnimal(b);
        f.allowAnimal(m);
    }
}
