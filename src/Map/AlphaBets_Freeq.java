package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class AlphaBets_Freeq {
    public static void main(String[] args) {
        String [] arr={"omi","OG","SatyaDha","Bagulbuva","Roy","Kanmani","Triginan Dootha"};
        Map<String ,Integer> map= new LinkedHashMap<>();
        for (String Names:arr){
            if (map.containsKey(Names)){
                map.put(Names,map.get(Names)+1);
            }
            else {
                map.put(Names,1);
            }
        }
        System.out.println(map);

    }
}
