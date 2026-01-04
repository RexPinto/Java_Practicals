package W4_InterFace;

class Lol{
    public int x;
    public Lol(int x){
        this.x=x;
    }   
    
}
public class Private_Public {
    public static void main(String args[]){
        Lol obj1=new Lol(3);
        System.out.println(obj1.x);
        obj1.x=10;
        Lol obj2=new Lol(15); 
        System.out.println(obj2.x);
        obj2.x=11; // only changes  in obj2
        System.out.println(obj2.x); // obj2 makes own copy of x
        System.out.println(obj1.x); // obj1 makes its own copy

    }


    
}
