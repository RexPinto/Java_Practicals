
public class String_2 {
    static void evendisplay(String s){
        for(int i=0;i<s.length();i+=2){
            char c =s.charAt(i);
            System.out.print(c);
        }
        
    }
    public static void main(String[] args) {
        evendisplay("HelloWorld");
    }
}
