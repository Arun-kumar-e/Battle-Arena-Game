import java.util.*;

abstract class Character{

    String name;
    int health;
    int cost;

    Character(String name, int health, int cost){
        this.name = name;
        this.health = health;
    }

    abstract void attack(Character enemy);

    void takeDamage(int damage){
        health -= damage;
        System.out.println(name + " takes "+ damage + " damage. Remaining health: " + health);
    }

    boolean isAlive(){
        return health > 0;
    }

}

class Skills{
    String name ;
    int power;
    int cost;

    Skills(String name, int power , int cost){
        this.name = name;
        this.power = power;
        this.cost = cost;
    }
}

class Warrior extends Character{

     Warrior(String name, int health , int stamina){
        super(name, health, stamina);
    }

    Skills heavy_attack = new Skills("Heavy Attack " , 30 , 15);
    Skills slash = new Skills("Slash ", 20 , 5);

    @Override
    void attack(Character enemy) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose your Attack: ");
        System.out.print("1. Heavy Attack ");
        System.out.print("2. Slash ");

        int choice = sc.nextInt();
        Skills s1 ;

        if (choice == 1) {
            s1 = heavy_attack ;
        }else if (choice == 2) {
            s1 = slash ;
        }else {
            System.out.println("Invalid Input");
            return;
        }

        System.out.println(name + " uses " + s1.name);
        enemy.takeDamage(s1.power);
        cost -= s1.cost;

    }

}

class Mage  extends Character{

    Mage(String name , int health , int mana ){
        super(name, health , mana );
    }

    Skills fire_ball = new Skills("Fire Ball ", 30 , 15);
    Skills ice_arrow = new Skills("Ice Arrow ", 20 , 8);

    void attack(Character enemy) {
        Random rand = new Random();

        int choice = rand.nextInt(2); // 0 or 1

        Skills selectedSkill;

        if (choice == 0) {
            selectedSkill = fire_ball;
        } else {
            selectedSkill = ice_arrow;
        }

        System.out.println(name + " uses " + selectedSkill.name);
        enemy.takeDamage(selectedSkill.power);
        cost -= selectedSkill.cost;
    }

}

 public class Main {
    public static void main(String[] args) {

        Warrior w1 = new Warrior("Warrior", 100, 80);
        Mage m1 = new Mage("Mage", 100, 80);

        int round = 1;

        while (w1.isAlive() && m1.isAlive()) {

            System.out.println("\n===== ROUND " + round + " =====");

            w1.attack(m1);

            // Check if Mage is still alive
            if (m1.isAlive()) {
                m1.attack(w1);
            }
            round++;
        }

        // Winner
        System.out.println("\n===== GAME OVER =====");
        if (w1.isAlive()) {
            System.out.println(w1.name + " wins!");
        } else {
            System.out.println(m1.name + " wins!");
        }



    }
}