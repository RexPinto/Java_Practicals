package W3_Inheritance;
import java.util.*;

class Calculator{
    public void add(double a, double b){
        System.out.println(a+b);
    }
    public void minus(double a, double b){
        System.out.println(a-b);
    }
    public void mul(double a, double b){
        System.out.println(a*b);
    }
    public void div(double a, double b){
        System.out.println(a/b);
    }

    void power(double a){
        System.out.println(a*a);
    }
}

class UCalculator extends Calculator{
    // super only to call super's constructor
    void remainder(double a,double b){
        System.out.println(a%b);
    }

    void power(double a){
        System.out.println("from child"+a*a);

    }
}


public class Inheritance_3 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        double n1=sc.nextDouble();
        double n2=sc.nextDouble();
        Calculator c= new Calculator();

        c.add(n1,n2);  // parent class only all
        c.minus(n1,n2);
        c.mul(n1,n2);
        c.div(n1,n2);

        UCalculator uc=new UCalculator();

        uc.remainder(n1,n2); // new fn in chidl
        uc.add(10,20);  // inherited frm parent
        uc.power(10);
        sc.close();

    }
}
