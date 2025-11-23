package Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Freq_Count {
    public static void main(String[] args) {
        int arr []={1,1,2,2,32,23,10,10,11};
        Map<Integer,Integer> freq= new LinkedHashMap<>();
        for(int numbers:arr){
            freq.put(numbers,freq.getOrDefault(numbers,0)+1);
        }
        Set<Map.Entry<Integer,Integer>> entries =freq.entrySet();

        for (Map.Entry<Integer,Integer> entry:entries){
            System.out.println(entry.getKey()+" occurs "+ entry.getValue());
        }
    }
}
