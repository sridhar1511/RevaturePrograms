package Com.Rev.Programs;

import java.util.Scanner;

public class fibbWithRegression {
	private static int fib(int i) {
		if(i==0)
		{
			return 0;
		}
		else if(i==1)
		{
			return 1;
		}
		else
		{
		return fib(i-1)+fib(i-2);
		}
		
	}

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=ip.nextInt();
		for(int i=0;i<=num;i++)
		{
			System.out.print(fib(i)+" ");
		}

	}

	

}
