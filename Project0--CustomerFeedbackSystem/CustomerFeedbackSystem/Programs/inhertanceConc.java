package Com.Rev.Programs;

import java.util.Scanner;

class Arithmetic {
    void addition(int a,int b){
        int sum=a+b;
        System.out.println(sum);
    }
    void subtraction(int a,int b){
        int sum=a-b;
        System.out.println(sum);
    }
    void multiplication(int a,int b){
        int sum=a*b;
        System.out.println(sum);
    }
    void division(int a,int b){
        int sum=a/b;
        System.out.println(sum);
    }

}
class Display extends Arithmetic {

    void cal( int n,int a,int b){
        switch(n){
            case 1:
                addition(a,b);
                break;
                case 2:
                    subtraction(a,b);
                    break;
                    case 3:
                        multiplication(a,b);
                        break;
                        case 4:
                            division(a,b);
                            break;
        }
    }

}
public class inhertanceConc {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 for addtion ---2 for subtraction ---3 for multiplication ---4 for division");
        int n=sc.nextInt();
        System.out.println("Enter the number");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Display d=new Display();
        d.cal(n,a,b);

    }
}
