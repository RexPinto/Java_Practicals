package W3_Inheritance;
class Language{
    public void fun1(){
        System.out.println("parent");
    }
    public void fun2(){
        System.out.println("Parent fun2");
    }
}

class Java extends Language{
    // overloaded
    public void fun1(int x){
        System.out.println("Overloaded Parent as well as Child lol");
    }
    // overrided
    public void fun1(){
        System.out.println("over rided parent fun1");
    }
    public void fun3(){
        System.out.println("Child fun3");
    }
}

public class Inheritance_6 {
    public static void main(String[] args) {
        Java j=new Java();
        Language l=new Java();
        Language l1=new Language();
        // ((Java)l1).fun3(); // here compiler is type casting Lang to Java doesnt care of parent child relation as it seen later in runtime as compiler think parent cant be type casted to child classs lol
        // but at runtime error will come as java cant use lang obj
        j.fun1(); // java class: fun1 fun2 fun3 fun1(1)
        l.fun1(); // lang only: but if overrided java fun1, fun 2 
        j.fun1(2);
        l.fun2();
        ((Java)l).fun3(); // type casted to Java reference type

        Language obj1=new Java();
        Java obj2=new Java();
        Language obj3= new Language();

        obj1.fun1(); // if overiding on a static fn it wont happen method hiding
        obj2.fun1();
        obj3.fun1(); 


    }
}
