

public class Functions {
    // function definition
    static int add(int x, int y){ // function header
        int result=x+y; // function body
        return result; // return statement
    }

    public static void main(String args[]){
        int a=5;
        int b=10;
        int sum=add(a,b); // function call
        System.out.println("Sum: "+sum);
    }
}
