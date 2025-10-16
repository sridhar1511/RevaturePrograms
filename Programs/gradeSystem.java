package Com.Rev.Programs;

import java.util.Scanner;

public class gradeSystem {
	public static void main(String[] args)
	{
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter your Mark");
		int grade=ip.nextInt();
		if(grade>=80)
		{
			System.out.println("Your Grade is : A");
		}
		else if(grade>=60 && grade<80)
		{
			System.out.println("Your Grade is : B");
		}
		else if(grade>=45 && grade<60)
		{
			System.out.println("Your Grade is : C");
		}
		else
		{
			System.out.println("You Failed Better Luck Next Time");
		}
		
	}

}
