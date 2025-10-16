package Com.Rev.Programs;

public class classCreation {
    int Sid;
    String Name;
    String Email;
    classCreation(int sid, String name, String email) {
        Sid = sid;
        Name = name;
        Email = email;

    }
    void display() {
        System.out.println("SID: " + Sid);
        System.out.println("Name: " + Name);
        System.out.println("Email: " + Email);
    }
    public static void main(String[] args) {
        classCreation c=new classCreation(101,"Sridhar","srid@123.gmail.com");
        c.display();

    }
}
