public class Payroll {
    int employeeNumber;
    String employeeName;
    String department;
     double salary;

    public Payroll(int empNum, String empNam, String dep) {
        this.employeeNumber = empNum;
        this.employeeName = empNam;
        this.department = dep;
    }

    public double calculateSalary() {
        return salary;

    }

    public void displayEmployeeDetails() {
        System.out.println("Employee Number: " + employeeNumber);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
    }

    static class FullTimeEmployee extends Payroll {
        public FullTimeEmployee(int empNum, String empNam, String dep) {
            super(empNum, empNam, dep);

        }
        double monthlySalary=25000.00;
        @Override
        public void displayEmployeeDetails() {
            System.out.println("=========== FULL TIME EMPLOYEE ===========");
            System.out.println("Employee Number: " + employeeNumber);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Department: " + department);
            System.out.println("Monthly Salary: " + monthlySalary);
        }
        @Override
        public double calculateSalary() {
            return monthlySalary;
        }

    }

    static class PartTimeEmployee extends Payroll {
        int hoursWorked=80;
        double hourlyRate=120.00;
        public PartTimeEmployee(int empNum, String empNam, String dep) {
            super(empNum, empNam, dep);

        }


        @Override
        public void displayEmployeeDetails() {
            System.out.println("=========== PART TIME EMPLOYEE ===========");
            System.out.println("Employee Number: " + employeeNumber);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Department: " + department);
            System.out.println("Hours Worked: " + hoursWorked);
            System.out.println("Hourly Rate: " + hourlyRate);
            System.out.println("Calculated Salary: " + calculateSalary());
        }

        @Override
        public double calculateSalary() {
            return hoursWorked*hourlyRate;
        }
    }
    public static void main(String[] args){

      FullTimeEmployee f1=new FullTimeEmployee(233001,"JAMES SMITH","ICT");
      f1.calculateSalary();

        PartTimeEmployee p2=new PartTimeEmployee(43533002,"THANDI MOKOENA","ADMIN");
        p2.calculateSalary();
        System.out.println(); 




    }
}