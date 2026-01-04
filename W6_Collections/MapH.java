import java.util.*;

public class MapH{
    public static void main(String args[]){
        Map<Integer, String> map = new HashMap<>(); 

        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        System.out.println(map);
        System.out.println(map.get(2));
        System.out.println(map.keySet());
        System.out.println(map.values());


        Iterator<Map.Entry<Integer, String>> itr = map.entrySet().iterator();  // entrySet() returns a set view of the mappings contained in this map

        while(itr.hasNext()){
            Map.Entry<Integer, String> entry = itr.next();
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        
    }
}
