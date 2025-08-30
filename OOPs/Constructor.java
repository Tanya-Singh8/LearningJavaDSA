package OOPs;

class ConstructorTypes {
    private String name;
    private int rollno;

    // 1. Default constructor
    public ConstructorTypes() {
        System.out.println("Default constructor called");
        this.name = "Tanya Singh";
        this.rollno = 28;
    }

    // 2. Parameterized constructor
    public ConstructorTypes(String name, int rollno) {
        System.out.println("Parameterized constructor called");
        this.name = name;
        this.rollno = rollno;
    }

    // 3. Constructor Overloading (same name, different parameters)
    public ConstructorTypes(String name) {
        this(name, 18); // 5. Constructor chaining using this()
        System.out.println("Overloaded constructor with name only called");
    }

    // 4. Copy constructor
    public ConstructorTypes(ConstructorTypes other) {
        System.out.println("Copy constructor called");
        this.name = other.name;
        this.rollno = other.rollno;

    }

    // Method to display student info
    public void display() {
        System.out.println("Name: " + name + ", Age: " + rollno);
    }
}

public class Constructor {

    public static void main(String[] args) {
        ConstructorTypes s1 = new ConstructorTypes(); // Default
        s1.display();

        ConstructorTypes s2 = new ConstructorTypes("Alice", 21); // Parameterized
        s2.display();

        ConstructorTypes s3 = new ConstructorTypes("Bob"); // Overloaded + Chaining
        s3.display();

        ConstructorTypes s4 = new ConstructorTypes(s2); // Copy
        s4.display();

    }
}
