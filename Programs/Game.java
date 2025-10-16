package Com.Rev.Programs;

import javax.swing.*;
import java.util.Scanner;

class Character{
   protected String name;
   protected int health;
    protected int attackPower;
   protected int defense;
   protected int speed;
   public Character(String name,int health,int attackPower,int defense,int speed){

       this.name=name;
       this.health=health;
       this.attackPower=attackPower;
       this.defense=defense;
       this.speed=speed;
   }
    public boolean is_alive()
    {
        return this.health>0;
    }
    public void take_Damage(int damage)
    {
        int dam=damage-this.defense;
        this.health-=damage;
        if(this.health<0)
        {
            this.health=0;
        }

    }
    public void attack(Character target)
    {
        System.out.println(name+ " is going to attack"+target.name);
        target.take_Damage(attackPower);
    }


}
class Warrior extends Character{
    int range;
    public Warrior(String name,int health,int attackPower,int defense,int speed,int range)
    {
        super(name, health, attackPower, defense, speed);
        this.range=range;
    }

    @Override
    public void attack(Character target)
    {
        int accutual_power=attackPower;
        if(health<(0.3*health))
        {
            System.out.println(this.name +"Enters Berserk mode NOw attack power will double");
            accutual_power=accutual_power*2;
            System.out.println(this.name+ "attacking"+target.name+ "Now"+this.name+" current health is "+this.health);
        }
        System.out.println(this.name+"attacking"+target.name);
        target.take_Damage(accutual_power);
    }
}


class Mage extends Character {
    int mana;

    public Mage(String name, int health, int attackPower, int defense, int speed, int mana) {
        super(name, health, attackPower, defense, speed);
        this.mana = mana;
    }

    @Override
    public void attack(Character target) {
        if(mana>=20)
        {
            System.out.println(this.name +" Spell attack on"+target.name);
            int damage=attackPower+15;
            target.take_Damage(damage);
            mana=mana-20;
            health=health-5;
            if(health<0)
            {
                health=0;
            }
            System.out.println(this.name+ "attacking"+target.name+ "Now"+this.name+" current health is "+this.health);

        }
        else {
            System.out.println("mana is on low power now weak attack starts");
                    target.take_Damage(attackPower/2);
        }

    }
}

    class Archery extends Character {
        double criticalChance;


        Archery(String name, int health, int attackPower, int defense, int speed, double criticalChance) {
            super(name, health, attackPower, defense, speed);
            this.criticalChance = criticalChance;
        }

        @Override
        public void attack(Character target) {
            double chance=Math.random();
            if(chance<criticalChance)
            {
                System.out.println(this.name +" Has Started critical ability now double damage for "+target.name);
                System.out.println(this.name+ "attacking"+target.name+ "Now"+this.name+" current health is "+this.health);
                        target.take_Damage(attackPower*2);
            }
            else {
                target.take_Damage(attackPower);
            }
        }
    }




    public class Game {
        public static void fight(Character c1, Character c2) {
            Character hero1, hero2;
            Character HeroWin;
            System.out.println(c1.name + " is Going to Figth with " + c2.name);
            if (c1.speed > c2.speed || c1.speed == c2.speed) {
                hero1 = c1;
                hero2 = c2;
            } else {
                hero1 = c2;
                hero2 = c1;
            }


        while(hero1.is_alive() && hero2.is_alive())

        {
            hero1.attack(hero2);
            if (!hero2.is_alive()) {
                HeroWin = hero1;
                System.out.println(HeroWin.name + " is Winner Of Match");
                break;
            }
            hero2.attack(hero1);
            if (!hero1.is_alive()) {
                HeroWin = hero2;
                System.out.println(HeroWin.name + " is Winner Of Match");
                break;
            }

        }
    }


        public static void main(String[] args) {
            Scanner ip=new Scanner(System.in);
            System.out.println("Welcome to the game Which is created by SRIDHAR ");
            System.out.println("Choose the character There are 3 Catagerys  1.Warrior-----2.Mage-----3.Archery   ");
            System.out.println("Enter  1 to Fight Between Warrior and Archery");
            System.out.println("Enter 2 to Fight Between Warrior and Mage");
            System.out.println("Enter 3 to Fight Between Mage and Archery");

            switch (ip.nextInt()) {
                case 1:
                   System.out.println("Enter name of Warrior,health ,attackPower,defense,speed,range in given order");
                   Warrior hero1=new Warrior(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt());
                   System.out.println("Enter name of Archery,health,attackPower,defense,speed,criticalChance in given order");
                   Archery hero2=new Archery(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextDouble());
                   fight(hero1,hero2);
                   break;
                   case 2:
                        System.out.println("Enter name of Warrior,health ,attackPower,defense,speed,range in given order");
                        Warrior hero3=new Warrior(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt());
                        System.out.println("Enter name of Mage,health ,attackPower,defense,speed,mana in given order");
                        Mage  hero4=new Mage(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt());
                        fight(hero3,hero4);
                        break;
                        case 3:
                            System.out.println("Enter name of Mage,health ,attackPower,defense,speed,mana in given order");
                            Mage  hero5=new Mage(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt());
                            System.out.println("Enter name of Archery,health,attackPower,defense,speed,criticalChance in given order");
                            Archery hero6=new Archery(ip.next(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextInt(), ip.nextDouble());
                            fight(hero5,hero6);
                            break;



            }




        }
    }
