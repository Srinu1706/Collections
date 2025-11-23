package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Map06 {
    public static void main(String[] args) {
        // HashMap is not synchronized, can have one null key and multiple null values
        // Hashtable is synchronized and will not allow duplicate keys, null key and null values are not allowed
        // ConcurrentHashMap is thread-safe with better performance, null keys and values are not allowed
        //If you dont need synchronization and thread safe go and use HashMpop
        //why concurent modifaction occurs at a time one thread should access ,to avoid this we are using we are using concureent modifcation
        Map<String, String> map = new ConcurrentHashMap<>();
        map.put("J2SE", "Core Java");
        map.put("J2EE", "Advance Java");
        map.put("Frameworks", "SpringBoot, Microservices");


        Set<Map.Entry<String, String>> entries = map.entrySet();


        for (Entry<String, String> e : entries) {
            System.out.println(e.getKey() + "  : " + e.getValue());

            map.put("UI", "JS HTML CSS Bootstrap React");
        }
        System.out.println(map);


    }
}