import java.util.Scanner;

class Vehicle {
    void start() {
        System.out.println("Vehicle Started");
    }

    void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car extends Vehicle {
    void calculateMileage(double distance, double fuel) {
        double mileage = distance / fuel;
        System.out.println("Car Mileage = " + mileage);
    }
}

class Bike extends Vehicle {
    void calculateFuelEfficiency(double distance, double fuel) {
        double efficiency = distance / fuel;
        System.out.println("Bike Fuel Efficiency = " + efficiency);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car car = new Car();
        Bike bike = new Bike();

        System.out.println("--- Car ---");
        car.start();

        System.out.print("Enter distance for Car = ");
        double d1 = sc.nextDouble();

        System.out.print("Enter fuel for Car = ");
        double f1 = sc.nextDouble();

        car.calculateMileage(d1, f1);
        car.stop();

        System.out.println("\n--- Bike ---");
        bike.start();

        System.out.print("Enter distance for Bike = ");
        double d2 = sc.nextDouble();

        System.out.print("Enter fuel for Bike = ");
        double f2 = sc.nextDouble();

        bike.calculateFuelEfficiency(d2, f2);
        bike.stop();

        sc.close();
    }
}