package Map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Freq_Count_Padhagatam {
    public static void main(String[] args) {
        String input="Chiru went padhaGatam sonusood live in padhaGatam where padhatam is HolyLand ram charn died in padhagatm";
        String arr[]=input.split(" ");
        Map<String ,Integer> map= new LinkedHashMap<>();
        for (String names:arr){
            map.put(names,map.getOrDefault(names,0)+1);
        }
        Set<Map.Entry<String,Integer>> entries =map.entrySet();
        for (Map.Entry<String,Integer> entry: entries){
            System.out.println(entry.getKey()+" occurs "+entry.getValue());
        }
    }
}
