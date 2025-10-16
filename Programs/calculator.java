package Com.Rev.Programs;

import java.util.Scanner;

public class calculator {
	private static int add(int a, int b) {
		return a+b;
	}
   private static int sub(int a, int b) {
		return a-b;
	}
   private static int mul(int a, int b) 
   {
	return a*b;
    }
   private static int div(int a, int b) {
		return a/b;
	}
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
         System.out.println("enter 1 number");
         int a=sc.nextInt();
         System.out.println("enter 2 number");
         int b=sc.nextInt();
         System.out.println("Enter The Operation");
         String op=sc.next();
         switch (op) {
         case "add":
             System.out.println(add(a,b));
             break;
         case "sub":
             System.out.println(sub(a,b));
             break;
         case "mul":
             System.out.println(mul(a,b));
             break;
         case "div":
             System.out.println(div(a,b));
             break;
     }
	}

	

}
