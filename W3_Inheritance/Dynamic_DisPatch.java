package W3_Inheritance;
import java.util.Scanner;
public class Dynamic_DisPatch {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Airplane[] a=new Airplane[3];
        a[0]=new Airplane(sc.nextLine());
        a[1]=new Boeing(sc.nextLine());
        a[2]=new AirBus(sc.nextLine());
        a[0].display();
        a[1].display();
        a[2].display();
        sc.close();

    }
}
class Airplane{
    private String model;
    Airplane(String m){
        model=m;
    }
    public void display(){
        System.out.println("Airplane Anonymous Model");
    }
    public String getModel(){
        return model;
    }
}

class Boeing extends Airplane{
    Boeing(String s){
        super(s);
    }
    public void display(){
        System.out.println("Boeing Model: " + super.getModel()); // can do getModel or super.getModel()
    }
}
class AirBus extends Airplane{
    AirBus(String s){
        super(s);
    }
    public void display(){
        System.out.println("AirBus Model: " + getModel());
    }
}
