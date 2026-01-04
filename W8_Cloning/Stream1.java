import java.util.*;
import java.util.stream.*;


public class Stream1{
    public static void main(String args[]){

        List<Integer> list=Arrays.asList(1,2,-4,7,10);
        Integer var1=list.stream().max(Integer::compare).get();
        System.out.println(var1);

        Optional<Integer> v=list.stream().max(Integer::compare);
        //1
        if(v.isPresent()){
            System.out.println(v.get());
        }
        else{
            System.out.println("No value");
        }
        // 2 
        int a=v.orElse(-1);
        System.out.println(a);

        // 3
        int b=v.orElseGet(()->0);

        // 4
        int c=v.orElseThrow(IllegalStateException::new);

        // 5 
        v.ifPresentOrElse(val->System.out.println(val),()->System.out.println("No value"));

        Optional<Double> maxrand=Stream.generate(Math::random).limit(5).max(Double::compare);
        System.out.println(maxrand.get());
    }
}