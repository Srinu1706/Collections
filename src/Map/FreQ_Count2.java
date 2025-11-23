package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class FreQ_Count2 {
    public static void main(String[] args) {
        int arr []={1,1,2,2,32,23,10,10,11};

        Map<Integer,Integer> map= new LinkedHashMap<>();
        for (int numbers:arr){
            if(map.containsKey(numbers)){
                map.put(numbers,map.get(numbers)+1);
            }
            else {
                map.put(numbers,1);
            }
        }
        System.out.println(map);
    }
}
