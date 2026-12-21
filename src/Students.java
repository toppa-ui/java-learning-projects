
import java.util.Scanner;

public class Students {
    String StudentName;
   int StudentNumber;
   String course;
     int age;

    public Students(String studentName, int studentNumber, String course, int age) {
        this.StudentName = studentName;
        this.StudentNumber = studentNumber;
        this.course = course;
        this.age = age;
    }
    public  static void displayStudentDetails(){}

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        displayStudentDetails();

        Students s1 = new Students("khutjo", 240676696, "dipict", 21 );
        Students s2 = new Students("kgomotso", 250787658, "dipict", 20);


        System.out.println("Student 1");
        System.out.println(" Name: " + s1.StudentName);
        System.out.println(" Student Number: " + s1.StudentNumber);
        System.out.println(" course : " + s1.course);
        System.out.println(" age : " + s1.age);

        System.out.println("Student 2");
        System.out.println(" Name: " + s2.StudentName);
        System.out.println(" Student Number: " + s2.StudentNumber);
        System.out.println(" course : " + s2.course);
        System.out.println(" age : " + s2.age);

    }
}
