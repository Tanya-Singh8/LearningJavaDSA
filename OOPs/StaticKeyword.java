package OOPs;

class StudentDetails {
    String name;
    static String School;

    public static void changeSchool() {
        School = "newSchool";
    }
}

public class StaticKeyword {
    public static void main(String[] args) {
        StudentDetails.School = "JNM";
        StudentDetails s1 = new StudentDetails();
        s1.name = "Tanya Singh";
        System.out.println(StudentDetails.School);
    }

}
