package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Map02 {
    public static void main(String[] args) {
        Map<Integer, String> m = new HashMap<>();
        m.put(123, "venkata Raju");
        m.put(374, "Kusuma");
        m.put(265, "Satish");
        m.put(134, "Srinivas");
        m.put(890, "Bhavani");
        m.remove(890);
        m.put(134,"Srinivas Bandaru");
        System.out.println( m.containsKey(123));
        System.out.println( m.containsValue("Srinivas Bandaru"));
//        System.out.println(m.put(381, "venkatesh"));
//        System.out.println(m.put(381, "K venkatesh"));
        System.out.println(m);
        System.out.println(m.keySet());// return only keys
        System.out.println(m.values()); // return type collection return only values
//        System.out.println(m.put(381,"K Srinivas"));
        Set<Map.Entry<Integer, String>> entries = m.entrySet();//return set of entries. key value pairs
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());

        }
    }
    }