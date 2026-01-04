
class Car{
    String model;
    int wheels;
    static int carcount; // independent of objects
    Car(String m, int w){
        model = m;
        wheels = w;
        carcount++;
    }

    void getname(){
        System.out.println("Model: "+model+" Wheels: "+wheels);
    }

    // static void tax_calc(){
    //     // cannot use non static members here
    //     System.out.println("10% tax apllicable on all cars");
    //     float tax=0.1f;
    // }

}

public class Static_1{
    public static void main(String args[]){
        Car c1 = new Car("BMW", 4);
        Car c2 = new Car("Audi", 4);
        Car c3 = new Car("Olvo", 8);

        c1.getname();
        c2.getname();
        c3.getname();

        System.out.println("Total cars: "+Car.carcount);
    }
}