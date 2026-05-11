import java.util.Scanner;

class Employee {
    double salary;

    void calculateSalary() {
        System.out.println("Salary = " + salary);
    }
}

class Manager extends Employee {

    void calculateBonus() {
        double bonus = salary * 0.20;
        salary = salary + bonus;
    }
}

class Developer extends Employee {

    void calculateIncentive() {
        double incentive = salary * 0.10;
        salary = salary + incentive;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Manager m = new Manager();
        Developer d = new Developer();

        System.out.print("Enter Manager Salary = ");
        m.salary = sc.nextDouble();

        m.calculateBonus();

        System.out.println("\n--- Manager Details ---");
        m.calculateSalary();

        System.out.print("\nEnter Developer Salary = ");
        d.salary = sc.nextDouble();

        d.calculateIncentive();

        System.out.println("\n--- Developer Details ---");
        d.calculateSalary();

        sc.close();
    }
}
