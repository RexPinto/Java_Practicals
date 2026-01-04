import java.util.*;
class Exception2{
   
 //implement function replace()
    public static char[] replace(char[] a,int i,char c){
        try{
            a[i]=c;

            return a;
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
            if (i>=a.length){
                a[a.length-1]=c;
                return a;
            }
            else
                throw e;
                
        }
    }
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        int i = sc.nextInt();
        char c = sc.next().charAt(0);
        try {
            String s2 = new String(replace(s1.toCharArray(), i, c)); // hello => [h,e,l,l,o]
            System.out.println(s2);
        } 
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
    