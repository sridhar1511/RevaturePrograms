package Com.Rev.Programs;

import java.util.Scanner;

public class evenNumbers {

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter the number Still to find even number");
		int num=ip.nextInt();
		for(int i = 0; i < num; ++i) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

	}

}
