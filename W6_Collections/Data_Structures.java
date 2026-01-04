import java.util.*;

public class Data_Structures{
    public static void main(String args[]){

        //-----------------------------------------

        //Al is super fast in accessing elements
        List<Integer> alist=new ArrayList<>();
        alist.add(10);  // method of List interface
        alist.add(20);
        alist.add(30);

        System.out.println("ArrayList elements:");
        for(int i=0;i<alist.size();i++){   // size also is method of List interface
            System.out.println(alist.get(i));  // method of List interface
        }

        //-----------------------------------------

        // LL differnt from AL is that LL is way slower than AL in accessing elements

        // then y is ll used? - because ll is very fast in adding and deleting elements
        List<Integer> llist=new LinkedList<>();
        llist.add(100);
        llist.add(200); 
        llist.add(300);

        System.out.println("LinkedList elements:");
        for(int i=0;i<llist.size();i++){
            System.out.println(llist.get(i));
        }

        //-----------------------------------------






        Object arr[]= null;
        Integer arr1[]={1,2,3,4,5};
        arr=arr1;

        System.out.println("Array elements:");
        for(Object num:arr){
            System.out.println(num);

        }
    }
}