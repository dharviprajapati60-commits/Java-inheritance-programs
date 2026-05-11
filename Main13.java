import java.util.Scanner;

class TaxPayer {
    double tax;

    void calculateTax() {
        System.out.println("Tax = " + tax);
    }
}

class Individual extends TaxPayer {

    void calculateTax(double income) {
        // 5% tax for individual
        tax = income * 0.05;
    }
}

class Company extends TaxPayer {

    void calculateTax(double income) {
        // 10% tax for company
        tax = income * 0.10;
    }
}

public class Main13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Individual ind = new Individual();
        Company comp = new Company();

        System.out.println("--- Individual Tax ---");
        System.out.print("Enter Income = ");
        double i1 = sc.nextDouble();

        ind.calculateTax(i1);
        ind.calculateTax();

        System.out.println();

        System.out.println("--- Company Tax ---");
        System.out.print("Enter Income = ");
        double i2 = sc.nextDouble();

        comp.calculateTax(i2);
        comp.calculateTax();

        sc.close();
    }
}
