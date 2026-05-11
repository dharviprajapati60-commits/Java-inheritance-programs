import java.util.Scanner;

class Ticket {
    double price;

    void calculatePrice() {
        System.out.println("Final Price = " + price);
    }
}

class MovieTicket extends Ticket {

    void calculatePrice(double amount) {
        // Movie ticket → normal price
        price = amount;
    }
}

class FlightTicket extends Ticket {

    void calculatePrice(double amount) {
        // Flight ticket → add 15% charges
        price = amount + (amount * 0.15);
    }
}

public class Main16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieTicket mt = new MovieTicket();
        FlightTicket ft = new FlightTicket();

        System.out.println("--- Movie Ticket ---");
        System.out.print("Enter Price = ");
        double p1 = sc.nextDouble();

        mt.calculatePrice(p1);
        mt.calculatePrice();

        System.out.println();

        System.out.println("--- Flight Ticket ---");
        System.out.print("Enter Price = ");
        double p2 = sc.nextDouble();

        ft.calculatePrice(p2);
        ft.calculatePrice();

        sc.close();
    }
}
