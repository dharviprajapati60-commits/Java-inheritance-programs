import java.util.Scanner;

class Payment {
    double amount;

    void processPayment() {
        System.out.println("Payment Processed = " + amount);
    }
}

class CreditCard extends Payment {

    void addProcessingFee(double amount) {
        this.amount = amount;
        double fee = amount * 0.02;
        this.amount = amount + fee;
    }
}

class UPI extends Payment {

    void validateUPI(double amount) {
        this.amount = amount;

        if (amount > 0) {
            System.out.println("UPI Validated");
        } else {
            System.out.println("Invalid UPI Amount");
        }
    }
}

public class Main8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CreditCard cc = new CreditCard();
        UPI upi = new UPI();

        System.out.println("--- Credit Card Payment ---");
        System.out.print("Enter Amount = ");
        double a1 = sc.nextDouble();

        cc.addProcessingFee(a1);
        cc.processPayment();

        System.out.println();

        System.out.println("--- UPI Payment ---");
        System.out.print("Enter Amount = ");
        double a2 = sc.nextDouble();

        upi.validateUPI(a2);
        upi.processPayment();

        sc.close();
    }
}
