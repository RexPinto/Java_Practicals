public class Static_2 {
    void fun2(){
        fun(); // allowed as no oject here is being used
    }
    static void fun(){
        System.out.println("Static method called");
        // fun2(); cant do this as this is non static call so a obj is required
    }
    public static void main(String[] args) {
        Static_2 obj = new Static_2();
        obj.fun2();
    }
    
}
