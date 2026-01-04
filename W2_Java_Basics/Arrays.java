
import java.util.*;
public class Arrays {
    public static void main(String args[]){
    int n;
    Scanner sc=new Scanner(System.in);
    n=sc.nextInt();
    int[] arr=new int[n] ;
    for(int i=0;i<n;i++){
        System.out.println("Enter element "+(i+1)+": ");
        arr[i]=sc.nextInt();
    }
    for(int i: arr){
        System.out.print(i+" ");
    }  
    System.out.println(arr.length); 
}
}