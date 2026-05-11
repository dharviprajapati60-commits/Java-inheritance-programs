import java.util.Scanner;

class Room {
    double cost;

    void calculateCost() {
        System.out.println("Room Cost = " + cost);
    }
}

class StandardRoom extends Room {

    void calculateCost(double amount) {
        // Standard Room → normal cost
        cost = amount;
    }
}

class DeluxeRoom extends Room {

    void calculateCost(double amount) {
        // Deluxe Room → 20% extra charges
        cost = amount + (amount * 0.20);
    }
}

public class Main15 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StandardRoom sr = new StandardRoom();
        DeluxeRoom dr = new DeluxeRoom();

        System.out.println("--- Standard Room ---");
        System.out.print("Enter Base Cost = ");
        double c1 = sc.nextDouble();

        sr.calculateCost(c1);
        sr.calculateCost();

        System.out.println();

        System.out.println("--- Deluxe Room ---");
        System.out.print("Enter Base Cost = ");
        double c2 = sc.nextDouble();

        dr.calculateCost(c2);
        dr.calculateCost();

        sc.close();
    }
}
