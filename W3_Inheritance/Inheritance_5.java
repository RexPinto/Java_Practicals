package W3_Inheritance;
// this is called inheritance as we r just using a function of some other class just for one purpose 



// here this is called has a relation/ aggregation; is a relation if for proper inheritcance 
class Counter{
    private int count; // if i put static here this will become staic for every counter object therefore we have to make it static for every class we use the coutner obj
    Counter(){
        count=0; 
    }
    public void increement(){ count++;}
    public int getcount(){ return count;}
} 

class Dog{
    static Counter c;  // we create object of COunter speific to each class thus making it accessible to all objects of dog
    public Dog(){ c=new Counter(); }
    public void woof(){ c.increement(); }
}

class Cat{
    static Counter c;  // make a reference type of counter class that is shared by all cat objects
    public Cat(){
        c=new Counter();
    }
    public void meow(){ c.increement(); }
}

public class Inheritance_5{
    public static void main(String[] args) {
        // Dog[] dogs={ new Dog(),new Dog()};
        // Cat[] cats={ new Cat(),new Cat(),new Cat()};

        // for(Dog i: dogs){
        //     i.woof();
        // }
        // for(Cat j: cats){
        //     j.meow();
        // }

        Dog d1=new Dog();
        Dog d2=new Dog();
        Cat c1=new Cat();
        d1.woof();d2.woof();d1.woof();
        c1.meow();

        // if u make a new object after thse call a new call will happen and everything resets as new  makes seperate memeory again

        // Dog d3=new Dog();
        // d3.woof();   will reset counter 
        System.out.println(d1.c.getcount()); // this will coiunt for every object creation 
        System.out.println(c1.c.getcount());
        
    }
}