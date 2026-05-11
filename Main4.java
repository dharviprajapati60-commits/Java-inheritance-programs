import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;

    void getDetails(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}

class UGStudent extends Student {

    void calculateGrade() {
        System.out.println("--- UG Student ---");
        System.out.println("Name = " + name);
        System.out.println("Roll No = " + rollNo);

        if (marks >= 80) {
            System.out.println("Grade = A");
        } else if (marks >= 60) {
            System.out.println("Grade = B");
        } else if (marks >= 40) {
            System.out.println("Grade = C");
        } else {
            System.out.println("Fail");
        }
    }
}

class PGStudent extends Student {

    void calculateGrade() {
        System.out.println("--- PG Student ---");
        System.out.println("Name = " + name);
        System.out.println("Roll No = " + rollNo);

        if (marks >= 75) {
            System.out.println("Grade = A+");
        } else if (marks >= 55) {
            System.out.println("Grade = A");
        } else if (marks >= 40) {
            System.out.println("Grade = B");
        } else {
            System.out.println("Fail");
        }
    }
}

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UGStudent ug = new UGStudent();
        PGStudent pg = new PGStudent();

        System.out.print("Enter UG Name = ");
        String n1 = sc.next();

        System.out.print("Enter UG Roll No = ");
        int r1 = sc.nextInt();

        System.out.print("Enter UG Marks = ");
        double m1 = sc.nextDouble();

        ug.getDetails(n1, r1, m1);

        System.out.print("\nEnter PG Name = ");
        String n2 = sc.next();

        System.out.print("Enter PG Roll No = ");
        int r2 = sc.nextInt();

        System.out.print("Enter PG Marks = ");
        double m2 = sc.nextDouble();

        pg.getDetails(n2, r2, m2);

        System.out.println();
        ug.calculateGrade();
        System.out.println();
        pg.calculateGrade();

        sc.close();
    }
}
