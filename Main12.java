import java.util.Scanner;

class FoodItem {
    double price;

    void calculatePrice() {
        System.out.println("Final Price = " + price);
    }
}

class Veg extends FoodItem {

    void calculatePrice(double amount) {
        price = amount;
    }
}

class NonVeg extends FoodItem {

    void calculatePrice(double amount) {
        price = amount + (amount * 0.10);
    }
}

public class Main12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Veg v = new Veg();
        NonVeg nv = new NonVeg();

        System.out.println("--- Veg Food ---");
        System.out.print("Enter Price = ");
        double p1 = sc.nextDouble();

        v.calculatePrice(p1);
        v.calculatePrice();

        System.out.println();

        System.out.println("--- Non-Veg Food ---");
        System.out.print("Enter Price = ");
        double p2 = sc.nextDouble();

        nv.calculatePrice(p2);
        nv.calculatePrice();

        sc.close();
    }
}
