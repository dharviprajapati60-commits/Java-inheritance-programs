import java.util.Scanner;

class GameCharacter {
    double damage;

    void calculateDamage() {
        System.out.println("Total Damage = " + damage);
    }
}

class Warrior extends GameCharacter {

    void calculateDamage(double baseDamage) {
        // Warrior → +30% extra damage
        damage = baseDamage + (baseDamage * 0.30);
    }
}

class Mage extends GameCharacter {

    void calculateDamage(double baseDamage) {
        // Mage → +50% extra damage
        damage = baseDamage + (baseDamage * 0.50);
    }
}

public class Main18 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Warrior w = new Warrior();
        Mage m = new Mage();

        System.out.println("--- Warrior ---");
        System.out.print("Enter Base Damage = ");
        double d1 = sc.nextDouble();

        w.calculateDamage(d1);
        w.calculateDamage();

        System.out.println();

        System.out.println("--- Mage ---");
        System.out.print("Enter Base Damage = ");
        double d2 = sc.nextDouble();

        m.calculateDamage(d2);
        m.calculateDamage();

        sc.close();
    }
}
