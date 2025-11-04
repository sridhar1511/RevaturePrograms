package Com.Rev.Programs;

import java.util.Scanner;

public class reveseSentances {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the sentence");
        String str=sc.nextLine();
        String str1="";
        String[] arr=str.split(" ");
        for(int i=arr.length-1;i>=0;i--)
        {
            str1=str1+arr[i]+" ";
        }
       System.out.println(str1);
    }
}
