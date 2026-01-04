package W4_InterFace;
class AbstractClass {
    public static void main(String[] args){
        Vehicle v1=new Car("Honda City");
        Vehicle v2=new Train("Express Line");
        System.out.println(v1.computeMileage());
        System.out.println(v2.computeMileage());
    }
}   

abstract class Vehicle{
    String name;
    Vehicle(String name){
        this.name=name;
    }

    abstract String computeMileage();
} 

class Car extends Vehicle{
    Car(String name){
        super(name);
    }

    public String computeMileage(){
        return "The mileage of car " + name + " is 15 km/l";
    }
}

class Train extends Vehicle{
    Train(String name){
        super(name);
    }

    public String computeMileage(){
        return "The mileage of train " + name + " is 25 km/l";
    }
}
