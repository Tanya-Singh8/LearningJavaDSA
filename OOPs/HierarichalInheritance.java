package OOPs;

class shape {
    public void area() {
        System.out.println("Display Area ");
    }
}

// Triangle class inherited shape class
class Triangle extends shape {
    public void TriArea(int l, int h) {
        System.out.println(0.5 * l * h);
    }
}

// Shape class inherited by Circle class
class Circle extends shape {
    public void CircleAarea(int r) {
        System.out.println((3.14) * r * r);
    }
}

public class HierarichalInheritance {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.CircleAarea(2);
        c.area();

        Triangle t = new Triangle();
        t.TriArea(1, 4);
        t.area();
    }
}
