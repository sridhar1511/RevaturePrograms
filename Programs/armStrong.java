package Com.Rev.Programs;

import java.util.Scanner;


public class armStrong {

    public static int count(int n) {
        int count=0;
        while(n!=0){
            count=count+1;
            n=n/10;
        }
        return count;
    }
    public static int amstrong(int n,int c){
        int ans=1;
        for(int i=1;i<=c;i++){
            ans=ans*n;
        }
        return ans;

    }

    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter the arm Number");
        int n = ip.nextInt();
        int n1=n;
        int count=count(n);
        int ans=0;
        while(n!=0){
            int rem=n%10;
            ans=ans+amstrong(rem,count);
            n=n/10;
        }
        System.out.println(n1==ans?"Armstrong Number":"not Armstrong Number");
    }

}
