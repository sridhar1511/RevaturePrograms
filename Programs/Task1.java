package Com.Rev.Programs;

class shape{
    void draw(){
        System.out.println("draw");
    }
}
class rectangle extends shape{
    void draw(){
        System.out.println("shape is rectangle");
    }
}
class circle extends shape{
    void draw(){
        System.out.println("shape is circle");
    }
}

public class Task1 {
    public static void main(String[] args) {
        circle cir = new circle();
        rectangle rec = new rectangle();
        cir.draw();
        rec.draw();

    }
}
