package Com.Rev.Programs;

import java.util.Scanner;
class person{
    String name;

    public person(String name){
        this.name=name;
    }
    void display(){
        System.out.println("Name: "+name);
    }

    @Override
    public String toString() {
        return "the name is"+this.name;
    }
    public int hashCode()
    {
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof person)
        {
            person p=(person)obj;
            return p.name.equals(this.name);
        }
        else {
            return false;
        }

    }
}

public class ObjectsMethod {
    public static void main(String args[]) {
        person p1=new person("James Bond");
        person p2=new person("James Bond");
        System.out.println("printing toString value");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());


    }
}
