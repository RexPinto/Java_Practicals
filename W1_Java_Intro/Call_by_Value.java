public class Call_by_Value{
    public static int add(int a, int b){
        System.out.println("Value of a before change inside add method: "+a);
        a=45;
        System.out.println("Value of a after change in add method: "+a);
        return a+b;
    }
    public static void main(String[] args) {
        int a=10;
        int b=20;
        int c=add(10,20); // call by value
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);
        System.out.println("Sum of a and b: "+c); 
    }
}  