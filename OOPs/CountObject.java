package OOPs;

class Student {
    static int count = 0; // static variable to count objects

    Student() {
        count++; // increment count every time a new object is created
    }

    static void showCount() {
        System.out.println("Total objects created: " + count);
    }

    public void avoid() {
        System.out.println("hi");
    }
}

public class CountObject {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.avoid();

        Student s2 = new Student();
        s2.avoid();

        Student s3 = new Student();
        s3.avoid();

        Student.showCount(); // Output: Total objects created: 3
    }

}
