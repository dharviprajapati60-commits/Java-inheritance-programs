import java.util.Scanner;

class Patient {
    double bill;

    void calculateBill() {
        System.out.println("Total Bill = " + bill);
    }
}

class InPatient extends Patient {

    void addRoomCharges(double roomCharges, double medicineCharges) {
        bill = roomCharges + medicineCharges;
    }
}

class OutPatient extends Patient {

    void addConsultationFee(double consultationFee, double medicineCharges) {
        bill = consultationFee + medicineCharges;
    }
}

public class Main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        InPatient in = new InPatient();
        OutPatient out = new OutPatient();

        System.out.println("--- In Patient ---");
        System.out.print("Enter Room Charges = ");
        double room = sc.nextDouble();

        System.out.print("Enter Medicine Charges = ");
        double med1 = sc.nextDouble();

        in.addRoomCharges(room, med1);
        in.calculateBill();

        System.out.println();

        System.out.println("--- Out Patient ---");
        System.out.print("Enter Consultation Fee = ");
        double fee = sc.nextDouble();

        System.out.print("Enter Medicine Charges = ");
        double med2 = sc.nextDouble();

        out.addConsultationFee(fee, med2);
        out.calculateBill();

        sc.close();
    }
}
