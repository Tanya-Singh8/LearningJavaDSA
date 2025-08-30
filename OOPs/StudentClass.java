package OOPs;

import java.util.Scanner;

class Student { // Student class
    String name;
    int rollNo;
    double percent;
}

class Car {
    String name;
    String type;
    int price;
}

public class StudentClass {
    public static void change(Student s) {
        s.name = "Rohan";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner is a class for taking input
        int z = sc.nextInt();
        System.out.println(z);
        sc.close();

        Student s1 = new Student(); // Declaration
        s1.name = "Tanya Singh";
        s1.rollNo = 28;
        s1.percent = 91.1;
        System.out.println(s1.name);

        // updation
        s1.name = "Taniya";
        System.out.println(s1.name);

        // passed by reference
        change(s1);
        System.out.println(s1.name);
        System.out.println(s1.rollNo + 12);
        System.out.println(s1.percent);

        Student s2 = new Student(); // s1,s2 are the object of class Student
        s2.name = "Nikki Singh";
        s2.percent = 90.8;
        s2.rollNo = 40;
        System.out.println(s2.name);
        System.out.println(s2.rollNo);
        System.out.println(s2.percent);

        Car c1 = new Car(); // c1 is the object of class Car
        c1.name = "Range Rover";
        c1.type = "hatchback";
        c1.price = 2000000;

    }
}
