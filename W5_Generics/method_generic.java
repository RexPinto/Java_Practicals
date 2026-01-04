public class method_generic {
    public static <T> T[] reverse(T[] x){
        T temobj; // any datatype
        for(int i=0; i<x.length/2; i++){
            temobj=x[i];
            x[i]=x[x.length-1-i];
            x[x.length-1-i]=temobj;
        }
        return x;
    }

    public static void main(String[] args){

        // int[] arr1={1,2,3,4,5}; but we cant use primitive data types in generics use Wrapper classes
        Integer arr1[]={1,2,3,4,5};
        String arr2[]={"apple","banana","grape","mango"};
        Character arr3[]={'a','b','c','d','e'};

        Integer rev1[]=reverse(arr1);
        String rev2[]=reverse(arr2);
        Character rev3[]=reverse(arr3);

        for(int i:rev1){
            System.out.print(i+" ");
        }
        System.out.println();
        for(String s:rev2){
            System.out.print(s+" ");
        }
        System.out.println();
        for(char c:rev3){
            System.out.print(c+" ");
        }
    }
}
