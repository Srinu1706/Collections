package Assignments;

import java.util.HashMap;
import java.util.Map;

public class Map01 {
    public static void main(String[] args) {
        String Input="Java is great and Java is powerful" ;
        String[] words=Input.split(" ");
        Map<String, Integer> map= new HashMap<>();
        for( String word:words){
        if(map.containsKey(word)){
        map.put(word,map.get(word)+1);
        }
        else{
            map.put(word,1);
        }
        }
        System.out.println(map);
    }
}
