import java.util.Scanner;

class Order {
    double total;

    void calculateTotal() {
        System.out.println("Total Amount = " + total);
    }
}

class OnlineOrder extends Order {

    void calculateTotal(double amount) {
        // Online order → add 5% delivery charge
        total = amount + (amount * 0.05);
    }
}

class StoreOrder extends Order {

    void calculateTotal(double amount) {
        // Store order → no extra charge
        total = amount;
    }
}

public class Main20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OnlineOrder oo = new OnlineOrder();
        StoreOrder so = new StoreOrder();

        System.out.println("--- Online Order ---");
        System.out.print("Enter Amount = ");
        double a1 = sc.nextDouble();

        oo.calculateTotal(a1);
        oo.calculateTotal();

        System.out.println();

        System.out.println("--- Store Order ---");
        System.out.print("Enter Amount = ");
        double a2 = sc.nextDouble();

        so.calculateTotal(a2);
        so.calculateTotal();

        sc.close();
    }
}