package Com.Rev.Programs;

import java.util.Scanner;

class student
{
    int studentID;
    String studentName;
    String studentEmail;

    public student(int studentID,String studentName,String studentEmail) {
        this.studentID=studentID;
        this.studentName=studentName;
        this.studentEmail=studentEmail;
    }

    @Override
    public String toString() {
        return "Student Id Is :"+studentID+" Name Is :"+studentName+" Email Is :"+studentEmail;
    }
}
public class task3 {
    public static void main(String[] args) {
        student s=new student(101,"Sridhar","121@gmail.com");
        System.out.println(s);
    }
}
