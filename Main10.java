import java.util.Scanner;

class Staff {
    double salary;

    void calculateSalary() {
        System.out.println("Final Salary = " + salary);
    }
}

class Teacher extends Staff {

    void addAllowance(double salary) {
        this.salary = salary;
        double allowance = salary * 0.15;
        this.salary = salary + allowance;
    }
}

class Clerk extends Staff {

    void addBonus(double salary) {
        this.salary = salary;
        double bonus = salary * 0.10;
        this.salary = salary + bonus;
    }
}

public class Main10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Teacher t = new Teacher();
        Clerk c = new Clerk();

        System.out.println("--- Teacher ---");
        System.out.print("Enter Salary = ");
        double s1 = sc.nextDouble();

        t.addAllowance(s1);
        t.calculateSalary();

        System.out.println();

        System.out.println("--- Clerk ---");
        System.out.print("Enter Salary = ");
        double s2 = sc.nextDouble();

        c.addBonus(s2);
        c.calculateSalary();

        sc.close();
    }
}
