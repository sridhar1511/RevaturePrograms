package Com.Rev.Programs;
class demo1
{
    void A()
    {
        System.out.println("this is demo1 class");
    }
}
class demo2  extends demo1
{
    void B()
    {
        System.out.println("this is demo2 class");
    }
}
class demo3 extends demo2
{
    void C()
    {
        System.out.println("this is demo3 class");
    }
}

public class multilevelInhertance {
    public static void main(String[] args)
    {
        demo3 obj = new demo3();
        obj.A();
        obj.B();
        obj.C();

    }



}
