package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
class  hello{
    @Override
    public String toString() {
       return "Srinivas";
    }
}
public class Map05 {
    public static void main(String[] args) {
//        Map<Object,String> M= new WeakHashMap()
        Map<Object,String> map= new HashMap<>();
        hello h =new hello();
        map.put(h,"Bandaru");
        System.out.println(map);
    }


}
