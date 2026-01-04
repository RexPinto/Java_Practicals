
import java.util.*;

public class Practice{
    public void sumofdigits(){
        int num= 34567;
        int sum=0;
        while (num>0){
            int r=num%10;
            sum+=r;
            num/=10;
        }
        System.out.println("The sum of digits is: "+sum);
    }

    public void multiplicationtable(){
        int n=5;
        for(int i=0;i<=10;i++){
            System.out.println(n*i);
        }
    }

    public void switcher(){
        int a=10;
        int b=20;
        char operator='+';
        switch(operator){
            case '+': {
                System.out.println(a+b);
                break;
            }
            case '-': {
                System.out.println(a-b);
                break;
            }
            case '*': {
                System.out.println(a*b);
                break;
            }
            case '/': {
                System.out.println(a/b);
                break;
            }
            default:{
                System.out.println("Invalid Operator");
            }
        }
    }

    void password(){
        int x;
        do{  // this will work for first password collection whie wont let user to enter wrong password
            System.out.println("Enter Password: ");
            Scanner sc=new Scanner(System.in);
            x=sc.nextInt();
        } while (x!=1234);
    }
     
    // void vowels(){
    //     String s="hello world";
    //     int len=s.length();
    //     int count=0;
    //     String v="aeiou";
    //     for(int i=0;i<len;i++){
    //         if (v.contains((String) s.charAt(i)))
    //     }
    // })


    void palindrome(String str){
        String s=str;
        String r="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            r=ch+r;

        }
        if (s.equals(r)){
            System.out.println(r+" "+ " is Palindrome");
        }
        else
        System.out.println("Not Palindrome");

    }
    public static void main(String args[]){
        Practice p=new Practice();
        p.sumofdigits();
        p.multiplicationtable();
        p.switcher();
        p.password();
    }
}