import java.util.Scanner;

class Course {
    double fee;

    void calculateFee() {
        System.out.println("Course Fee = " + fee);
    }
}

class FreeCourse extends Course {

    void calculateFee(double amount) {
        // Free course → no fee
        fee = 0;
    }
}

class PaidCourse extends Course {

    void calculateFee(double amount) {
        // Paid course → add 18% GST
        fee = amount + (amount * 0.18);
    }
}

public class Main14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FreeCourse fc = new FreeCourse();
        PaidCourse pc = new PaidCourse();

        System.out.println("--- Free Course ---");
        System.out.print("Enter Base Fee = ");
        double f1 = sc.nextDouble();

        fc.calculateFee(f1);
        fc.calculateFee();

        System.out.println();

        System.out.println("--- Paid Course ---");
        System.out.print("Enter Base Fee = ");
        double f2 = sc.nextDouble();

        pc.calculateFee(f2);
        pc.calculateFee();

        sc.close();
    }
}
