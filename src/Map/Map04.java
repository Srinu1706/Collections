package Map;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class Map04 {
    //IdentityHashMap
    public static void main(String[] args) {
      //  Map<Object,String> map = new HashMap<>();
       Map<Object,String> map = new IdentityHashMap<>();

        //through literals
//        String s1= "Java";
//        String s2="Java";
        //String Objects
        String s1= new String("Java");
        String s2= new String("Java");
        map.put(s1,"Is Difficult");
        map.put(s2 ,"Is Simple");
        System.out.println(map);

    }
}
