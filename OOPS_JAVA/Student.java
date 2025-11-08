package OOPS_JAVA;

public class Student{
     String name;
     private int rollno;
     int percentage;
     static int noOfStudents = 0;
     
    //  public Student()
    //  {
    //     System.out.println("Welcome  object initiliazation is done! ");
    //  }
     public Student(String name,int rollno,int percentage)
     {
        this.name = name;
        this.rollno =  rollno;
        this.percentage = percentage;
        noOfStudents++;
     }

     public void setter(int rollno)
     {
         this.rollno = rollno;
     }

     public int getter()
     {
         return this.rollno;
     }
}