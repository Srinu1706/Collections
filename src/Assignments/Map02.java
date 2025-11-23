package Assignments;

import java.util.HashMap;
import java.util.Map;

public class Map02 {
    public static void main(String[] args) {
        String input="hellow word";
        char [] words=input.toLowerCase().toCharArray();
        Map<Character,Integer> map=new HashMap<>();
        for ( char word:words){
            if (isvowel(word)) {
                if (map.containsKey(word)) {
                    map.put(word, map.get(word) + 1);
                }
            else {
            map.put(word,1);
        }}
        }
        System.out.println(map);
    }
    private  static  boolean isvowel(char ch){
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u';
    }
}
