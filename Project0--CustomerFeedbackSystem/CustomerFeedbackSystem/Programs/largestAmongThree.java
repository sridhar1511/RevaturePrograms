package Com.Rev.Programs;

import java.util.Scanner;

public class largestAmongThree {

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter 1 number");
		int n1=ip.nextInt();
		System.out.println("Enter 2 number");
		int n2=ip.nextInt();
		System.out.println("Enter 3 number");
		int n3=ip.nextInt();
		if(n1>n2 && n1>n3)
		{
			System.out.println("The greaters number is" +n1);
		}
		else if(n2>n1 && n2>n3)
		{
			System.out.println("The greaters number is" +n2);
		}
		else
		{
			System.out.println("The greaters number is" +n3);
		}
	}

}
