import java.util.Scanner;

class Policy {
    double premium;

    void calculatePremium() {
        System.out.println("Premium = " + premium);
    }
}

class LifePolicy extends Policy {

    void calculatePremium(double amount) {
        premium = amount * 0.08;
    }
}

class HealthPolicy extends Policy {

    void calculatePremium(double amount) {
        premium = amount * 0.10;
    }
}

public class Main11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LifePolicy lp = new LifePolicy();
        HealthPolicy hp = new HealthPolicy();

        System.out.println("--- Life Policy ---");
        System.out.print("Enter Amount = ");
        double a1 = sc.nextDouble();

        lp.calculatePremium(a1);
        lp.calculatePremium();

        System.out.println();

        System.out.println("--- Health Policy ---");
        System.out.print("Enter Amount = ");
        double a2 = sc.nextDouble();

        hp.calculatePremium(a2);
        hp.calculatePremium();

        sc.close();
    }
}
