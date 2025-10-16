package Com.Rev.Programs;

 interface parent{
    public void addition(int a,int b);
}
interface child extends parent{
     public void subtraction(int a,int b);
}
class grandchild implements child{
    public void addition(int a,int b){
        System.out.println("Addition is"+a+b);
    }
    public void subtraction(int a,int b){
        System.out.println("Subtraction is"+a+b);
    }
}

public class interfaceExample {
    public static void main(String[] args) {
        grandchild obj=new grandchild();
        obj.addition(1,2);
        obj.subtraction(3,4);
    }
}
