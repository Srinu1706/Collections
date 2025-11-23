package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//program for character count from a given string
public class Map03 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter a String");
         String str= s.nextLine();
        Map<Character,Integer> map=new HashMap<>();
        char [] charArray=str.toCharArray();
        for(char c:charArray){
        if(map.containsKey(c)){
            map.put(c,map.get(c)+1);
        }else{
            map.put(c,1);
        }

        }
        System.out.println(charArray);
        System.out.println(map);
    }
}
