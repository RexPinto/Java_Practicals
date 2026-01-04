public class Call_by_Value_of_Ref{
    public static void swap(int[] a, int[] b){  // a[i] n b[i] is here being send with reference value(memory location)
        for(int i=0;i<a.length;i++){
            int temp=a[i];
            a[i]=b[i];
            b[i]=temp;
        }
    }
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int[] b={6,7,8,9,10};
        // for non primitive dtypes: arrays, objects
        
        swap(a,b); // call by refernece but java does not have call by reference it is call by value of reference
        for(int j: a){
            System.out.print(j+" ");
        }
    }
}  