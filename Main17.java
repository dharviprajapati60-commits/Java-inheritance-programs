import java.util.Scanner;

class Subscription {
    double amount;

    void calculateAmount() {
        System.out.println("Final Amount = " + amount);
    }
}

class Monthly extends Subscription {

    void calculateAmount(double amt) {
        // Monthly → normal amount
        amount = amt;
    }
}

class Yearly extends Subscription {

    void calculateAmount(double amt) {
        // Yearly → 20% discount
        amount = amt - (amt * 0.20);
    }
}

public class Main17 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Monthly m = new Monthly();
        Yearly y = new Yearly();

        System.out.println("--- Monthly Subscription ---");
        System.out.print("Enter Amount = ");
        double a1 = sc.nextDouble();

        m.calculateAmount(a1);
        m.calculateAmount();

        System.out.println();

        System.out.println("--- Yearly Subscription ---");
        System.out.print("Enter Amount = ");
        double a2 = sc.nextDouble();

        y.calculateAmount(a2);
        y.calculateAmount();

        sc.close();
    }
}