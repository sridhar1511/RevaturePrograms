package Com.Rev.Programs;
 abstract class amimal
{
    abstract void sleep();
    abstract void eat();
    void sound(){
        System.out.println("sounding");
    }
}
abstract class routin extends amimal
{
     void sleep(){
         System.out.println("sleeping");
     }
}
class natue extends routin
{
    void eat(){
        System.out.println("eating");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        natue n = new natue();
        n.sleep();
        n.eat();
        n.sound();


    }
}
