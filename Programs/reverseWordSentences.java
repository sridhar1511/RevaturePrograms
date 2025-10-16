package Com.Rev.Programs;

import java.util.Scanner;

public class reverseWordSentences {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the sentence");
        String str=sc.nextLine();
        String str1="";
        String[] arr=str.split(" ");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=arr[i].length()-1;j>=0;j--)
            {
                str1=str1+arr[i].charAt(j);
            }
            str1=str1+" ";

        }
        System.out.println(str1);
    }
}
