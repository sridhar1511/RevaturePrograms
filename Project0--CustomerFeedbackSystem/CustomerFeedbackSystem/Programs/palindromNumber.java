package Com.Rev.Programs;

import java.util.Scanner;

public class palindromNumber {
	public static void main(String[] args)
	{
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter the Number");
		int n=ip.nextInt();
		int n1=n;
		int rev=0;
		while(n!=0)
		{
			int rem=n%10;
			rev=(rev*10)+rem;
			n=n/10;
		}
		if(n1==rev)
		{
			System.out.println("Palindrom");
		}
		else
		{
			System.out.println("Palindrom");
		}
		
	}

}
