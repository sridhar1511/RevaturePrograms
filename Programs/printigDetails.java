package Com.Rev.Programs;

import java.util.Scanner;

public class printigDetails {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.next();
        System.out.println("Enter your Age");
        int age = sc.nextInt();
        System.out.println("Enter your Address");
        String address = sc.next();
        System.out.println("         Details");
        System.out.println("------------------------");
        System.out.println("Details");
        System.out.println("Name :" + name);
        System.out.println("Age :" + age);
        System.out.println("Address :" + address);

	}

}
