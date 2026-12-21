public class Employee {
    String employeeName;
    int employeeNumber;
    String department;
    int salary;

    public Employee(String employeeName,int employeeNumber,String department,int salary){
        this.employeeName=employeeName;
        this.employeeNumber=employeeNumber;
        this.department=department;
        this.salary=salary;
    }
    public static void displayEmployeeDetails(){}

    public static void main(String[] args){
        displayEmployeeDetails();
        Employee e1=new Employee("khutjo",23566,"ICT",200000);
        Employee e2=new Employee("kgomotso",24556,"fianance",45000);

        System.out.println("Employee 1");
        System.out.println("Name :" + e1.employeeName);
        System.out.println("Employee Number : " + e1.employeeNumber);
        System.out.println("Department :" + e1.department);
        System.out.println("Salary : R"+e1.salary);

        System.out.println("Employee 2");
        System.out.println("Name :" + e2.employeeName);
        System.out.println("Employee Number : " + e2.employeeNumber);
        System.out.println("Department :" + e2.department);
        System.out.println("Salary : R"+e2.salary);
    }








}
