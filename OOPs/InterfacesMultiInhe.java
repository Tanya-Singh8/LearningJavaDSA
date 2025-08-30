package OOPs;

interface Animal {
    public void walk();
}

interface herbivore {
}

// Multiple inheritance is done with the help of interfaces
class Horse implements Animal, herbivore {
    public void walk() {
        System.out.println("Walks on four legs");
    }

}

public class InterfacesMultiInhe {
    public static void main(String[] args) {
        Horse h1 = new Horse();

        h1.walk();

    }
}
