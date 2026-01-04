
public class String_1 {
    public static void main(String[] args) {
        String name1="Rex"; // immutable in nature a string pool

        // or 
        String name2=new String("Rex"); 
        //print

        System.out.println(name1+" "+name2); 
        // charAt, length, substring etc etc..... 

        System.out.println(Math.pow(3,5));
        System.out.println(name1==name2); // false as compares memory location
        
    }
}
