import java.util.Scanner;

class Product {
    double price;

    void calculatePrice() {
        System.out.println("Final Price = " + price);
    }
}

class Electronics extends Product {

    void applyWarranty(double price) {
        this.price = price;
        double warrantyCost = price * 0.10;
        this.price = price + warrantyCost;
    }
}

class Clothing extends Product {

    void applyDiscount(double price) {
        this.price = price;
        double discount = price * 0.20;
        this.price = price - discount;
    }
}

public class Main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Electronics e = new Electronics();
        Clothing c = new Clothing();

        System.out.println("--- Electronics ---");
        System.out.print("Enter Price = ");
        double p1 = sc.nextDouble();

        e.applyWarranty(p1);
        e.calculatePrice();

        System.out.println();

        System.out.println("--- Clothing ---");
        System.out.print("Enter Price = ");
        double p2 = sc.nextDouble();

        c.applyDiscount(p2);
        c.calculatePrice();

        sc.close();
    }
}
