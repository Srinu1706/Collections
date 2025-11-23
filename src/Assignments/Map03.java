package Assignments;

import java.util.HashMap;
import java.util.Map;

public class Map03 {
    public static void main(String[] args) {
        String input="aabbcde";
        Map<Character,Integer> map= new HashMap<>();
        char words[]=input.toCharArray();
        for (char word:words){
            if (map.containsKey(word)){
                map.put(word, map.get(word)+1);
            }
            else {
                map.put(word,1);
            }
        }
        for(int i=0;i<=input.length();i++){
            char c=input.charAt(i);
            if (map.get(c)==1){
                System.out.println("First non-repeating character: " + c);
                break;
            }
        }
//        System.out.println(map);
    }

}
