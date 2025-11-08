package OOPS_JAVA;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student("Amit Singh",35,85);
        // s1.name = "Amit Singh";
        // s1.setter(35);
        // s1.percentage = 85;

        Student s2 = new Student("Ajay Raj ",12,68);
        Student s3 = new Student("Vikash Verma ",20,75);
        System.out.println(s2.name);
        System.out.println(s1.name);
        System.out.println(s1.getter());
        System.out.println(Student.noOfStudents);
    }
}
