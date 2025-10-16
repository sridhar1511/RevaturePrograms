package Com.Rev.Programs;

import java.util.Scanner;

class employee
{
    int eid;
    String employeeName;
    String employeePosition;
    String employeeSalary;

    public employee(int eid, String employeeName, String employeePosition, String employeeSalary) {
        this.eid = eid;
        this.employeeName =  employeeName;
        this.employeePosition = employeePosition;
        this.employeeSalary = employeeSalary;
    }
    void  display()
    {
        System.out.println("====================================");
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Position: " + employeePosition);
        System.out.println("Employee Salary: " + employeeSalary);
        System.out.println("====================================");
    }
}

public class FiveEmployeeDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter How Many Record Insert");
        int howMany = sc.nextInt();
        int check=1;
        employee [] emp = new employee[howMany];
        for (int i = 0; i < howMany; i++)
        {
            System.out.println("Enter"+ check+"st  Employee Details");
            System.out.println("Employee Id: ");
            int eid = sc.nextInt();
            System.out.println("Employee Name: ");
            String employeeName = sc.next();
            System.out.println("Employee Position: ");
            String employeePosition = sc.next();
            System.out.println("Employee Salary: ");
            String employeeSalary = sc.next();
            emp[i] = new  employee(eid, employeeName, employeePosition, employeeSalary);
            check++;
        }
        for(employee e:emp)
        {
            e.display();
        }


    }
}
