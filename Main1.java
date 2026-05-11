
import java.util.Scanner;

class Account {
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        balance = balance - amount;
    }
}

class SavingsAccount extends Account {

    void calculateInterest() {
        double interest = balance * 0.05;
        balance = balance + interest;
    }
}

class CurrentAccount extends Account {

    void calculateOverdraft() {
        double overdraftLimit = 5000;
        double overdraftUsed = 0;

        if (balance < 0) {
            overdraftUsed = -balance; 
            System.out.println("You are using overdraft of " + overdraftUsed);
        } else {
            System.out.println("You are not using any overdraft");
        }

        System.out.println("Your overdraft limit is " + overdraftLimit);
    }
}

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingsAccount sa = new SavingsAccount();
        CurrentAccount ca = new CurrentAccount();

        System.out.print("Enter Savings Account Balance = ");
        sa.balance = sc.nextDouble();

        System.out.print("Enter deposit in Savings = ");
        sa.deposit(sc.nextDouble());

        System.out.print("Enter withdraw from Savings = ");
        sa.withdraw(sc.nextDouble());

        sa.calculateInterest();

        System.out.println("\n--- Savings Account ---");
        System.out.println("Final Balance = " + sa.balance);

        System.out.print("\nEnter Current Account Balance = ");
        ca.balance = sc.nextDouble();

        System.out.print("Enter deposit in Current = ");
        ca.deposit(sc.nextDouble());

        System.out.print("Enter withdraw from Current = ");
        ca.withdraw(sc.nextDouble());

        System.out.println("\n--- Current Account ---");
        System.out.println("Final Balance = " + ca.balance);

        ca.calculateOverdraft();

        sc.close();
    }
}