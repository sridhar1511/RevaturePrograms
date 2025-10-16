package Com.Rev.Programs;

import java.util.Scanner;

public class FactorialOfNumber {
	public static void main(String[] args)
	{
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=ip.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		System.out.println("The Factorial of "+n+" is "+fact);
	}

}
