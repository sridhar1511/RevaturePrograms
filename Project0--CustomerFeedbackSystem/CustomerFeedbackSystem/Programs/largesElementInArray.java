package Com.Rev.Programs;

import java.util.Scanner;

public class largesElementInArray {
    public static void main(String[] args) {
       int arr[]={10,20,30,20,50,20};
       int largeElement=0;
       for(int i=0;i<arr.length-1;i++)
       {
           if(arr[i]>arr[i+1])
           {
               largeElement=arr[i];
           }
       }
       System.out.println(largeElement);
    }
}
