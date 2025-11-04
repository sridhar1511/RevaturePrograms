package Com.Rev.Programs;

import java.util.Scanner;

class top{
    int employeeId;
    top(int employeeId){
        this.employeeId=employeeId;
    }
}
class middle extends top{
    String employeeName;
    middle(int employeeId,String employeeName){
        super(employeeId);
        this.employeeName=employeeName;
    }
}
class bottom extends middle{
    String position;
    bottom(int employeeId,String employeeName,String position){
        super(employeeId,employeeName);
        this.position=position;

    }
}


public class task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the id ");
        int id=sc.nextInt();
        System.out.println("Enter the name ");
        String name=sc.next();
        System.out.println("Enter the position ");
        String position=sc.next();
        bottom br=new bottom(id,name,position);
        System.out.println("The Id Is "+ br.employeeId);
        System.out.println("The Name Is "+ br.employeeName);
        System.out.println("The Position Is "+ br.position);
        sc.close();


    }
}
