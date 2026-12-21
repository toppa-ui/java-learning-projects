import java.util.Scanner;
public class Calculator {

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

System.out.println(" enter first number: ");
int num1=input.nextInt();
System.out.println(" enter the operator ");
String Operator=input.next();
System.out.println(" enter second number: ");
int num2= input.nextInt();

int res=0;

if(Operator.equals("+")){
    res = num1+num2;
} else if (Operator.equals("-")) {
    res=num1-num2;
}
else if(Operator.equals("*")){
    res=num1*num2;
}
else if(Operator.equals("/")){
    res=num1/num2;
}
else if(Operator.equals("%")){
    res=num1%num2;
}
else{
    System.out.println("invalid number");
}
System.out.println(" your stupid answer is "+res);
    }
}
