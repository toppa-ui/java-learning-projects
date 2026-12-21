import java.util.Scanner;
public class myScanner {
     static int sum,num1,num2;
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

     System.out.println("enter a number: ");
     int num1= input.nextInt();
        System.out.println("enter a new number: ");
        int num2=input.nextInt();
        sum=num1+num2;
        System.out.println("the total is : " + sum );

    }

}
