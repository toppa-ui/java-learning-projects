import java.util.Scanner;
public class Grading {
    static String name;
    static int mark;
    static char grade;
    static String result;





    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("ENTER STUDENT NAME: ");
        String name= input.next();
        System.out.println("ENTER MARK");
        int mark= input.nextInt();


        if(mark>=80&&mark<=100){
             result="Distinction";
             grade='A';
        }
       else if(mark>=60&&mark<=74){
             result="Pass";
             grade='B';}
        else if(mark>=50&&mark<=59){
             result="Pass";
             grade='C';}
        else if(mark>=40&&mark<=49){
             result="Pass";
             grade='D';}
        else{
             result="Fail";
             grade='F';}

        System.out.println("Student "+ name + " with a mark of "+ mark + " has a grade of "+grade+" has a result of "+result);










    }


}
