package OOPs;

//superclass or parentclass or baseclass 

class Animal {
    public void eat() {
        System.out.println("This animal eats food");
    }
}

// subclass or childclass or derivedclass

class Dog extends Animal { // Single inheritance
    public void bark() {
        System.out.println("The dog barks");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.bark(); // dog's own method
        dog.eat(); // inherited method
    }
}
