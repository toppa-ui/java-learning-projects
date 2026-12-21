import java.util.Scanner;

public class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void
    displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);

    }

    static class SavingsAccount extends BankAccount {

        double interestRate = 0.05;

        public SavingsAccount(int accountNumber, String accountHolder, double balance) {
            super(accountNumber, accountHolder, balance);
        }

        public double calculateInterest() {
            return balance * interestRate;
        }

        public void displayAccountDetails() {
            System.out.println("============ SAVINGS ACCOUNT ============");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Balance: " + balance);
            System.out.println("Interest Rate: " + (interestRate * 100) + "%");
            System.out.println("Interest Earned: " + calculateInterest());
        }
    }

    static class CurrentAccount extends BankAccount {

        double overdraftLimit = 2000.00;

        public CurrentAccount(int accountNumber, String accountHolder, double balance) {
            super(accountNumber, accountHolder, balance);
        }

        public void displayAccountDetails() {
            System.out.println("============ CURRENT ACCOUNT ============");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Balance: " + balance);
            System.out.println("Overdraft Limit: " + overdraftLimit);
        }
    }

    public static void main(String[] args) {

        SavingsAccount b1 =
                new SavingsAccount(125255552, "Khutjo Mphahlele", 10000.00);

        b1.displayAccountDetails();

        System.out.println();

        CurrentAccount b2 =
                new CurrentAccount(343545545, "Sarah Jones", 8000.00);

        b2.displayAccountDetails();

        double withdrawal = 9000;

        System.out.println("Withdrawal: " + withdrawal);

        b2.withdraw(withdrawal);

        System.out.println("Remaining Balance: " + b2.balance);
    }
}