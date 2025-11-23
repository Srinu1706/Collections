package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Map07 {
    public static void main(String[] args) {
        Map<Integer,String> map= new HashMap<>();
        map.put(1,"Raviteja");
        map.put(2,"Sharan");
        map.put(3,"Satish");
        System.out.println(map.get(3));
           Set<Map.Entry<Integer,String>> entries=map.entrySet();
           for (Map.Entry<Integer,String> entry:entries){
               System.out.println(entry.getKey()+" :" +entry.getValue());
           }
        System.out.println(entries);
        System.out.println(map);
    }
}
