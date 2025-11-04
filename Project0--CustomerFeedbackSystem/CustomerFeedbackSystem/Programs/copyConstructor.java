package Com.Rev.Programs;

public class copyConstructor {
    int Sid;
    String Name;
    String Email;
    static String address="kamatchi";

    copyConstructor(int sid, String name, String email) {
        Sid = sid;
        Name = name;
        Email = email;

    }
    copyConstructor(copyConstructor c)
    {
        Name=c.Name;
        Email=c.Email;
        Sid=c.Sid;
    }
    void display() {
        System.out.println("SID: " + Sid);
        System.out.println("Name: " + Name);
        System.out.println("Email: " + Email);
        System.out.println("Address: " + address);
    }
    public static void main(String[] args) {
            copyConstructor c=new copyConstructor(101,"Sridhar","srid@123.gmail.com");
        copyConstructor c1=new copyConstructor(c);
        copyConstructor.address="Sathgar";
        c.display();

        c1.display();

    }
}
