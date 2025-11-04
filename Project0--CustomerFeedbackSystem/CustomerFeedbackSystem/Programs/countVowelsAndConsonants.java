package Com.Rev.Programs;

import java.util.Scanner;

public class countVowelsAndConsonants {

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter the Sentences");
		String s=ip.nextLine();
		s=s.toLowerCase();
		
		int vowelCount=0;
		int consoCount=0;
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c>='a' && c<='z')
			{
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
				{
					vowelCount++;
				}
				else
				{
					consoCount++;
				}
			}
			
		}
		System.out.println("Total Vowels Count is" +vowelCount);
		System.out.println("Total consonent Count is" +consoCount);
	}

}
