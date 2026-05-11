import java.util.Scanner;

class Transport {
    double fare;

    void calculateFare() {
        System.out.println("Fare = " + fare);
    }
}

class Bus extends Transport {

    void calculateFare(double distance) {
        fare = distance * 2; // bus rate per km
    }
}

class Train extends Transport {

    void calculateFare(double distance) {
        fare = distance * 1.5; // train rate per km
    }
}

public class Main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Bus bus = new Bus();
        Train train = new Train();

        System.out.println("--- Bus ---");
        System.out.print("Enter Distance = ");
        double d1 = sc.nextDouble();

        bus.calculateFare(d1);
        bus.calculateFare();

        System.out.println();

        System.out.println("--- Train ---");
        System.out.print("Enter Distance = ");
        double d2 = sc.nextDouble();

        train.calculateFare(d2);
        train.calculateFare();

        sc.close();
    }
}
