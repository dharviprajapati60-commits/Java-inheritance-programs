import java.util.Scanner;

class Item {
    String status;

    void checkExpiry() {
        System.out.println("Status = " + status);
    }
}

class Perishable extends Item {

    void checkExpiry(int days) {
        // Perishable → expiry check
        if (days <= 0) {
            status = "Expired";
        } else {
            status = "Not Expired";
        }
    }
}

class NonPerishable extends Item {

    void checkExpiry(int days) {
        // Non-perishable → no expiry
        status = "No Expiry";
    }
}

public class Main19 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Perishable p = new Perishable();
        NonPerishable np = new NonPerishable();

        System.out.println("--- Perishable Item ---");
        System.out.print("Enter Days Left = ");
        int d1 = sc.nextInt();

        p.checkExpiry(d1);
        p.checkExpiry();

        System.out.println();

        System.out.println("--- Non-Perishable Item ---");
        System.out.print("Enter Days (any value) = ");
        int d2 = sc.nextInt();

        np.checkExpiry(d2);
        np.checkExpiry();

        sc.close();
    }
}