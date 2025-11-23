package Map;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class array {

    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,2,3,4,5,6,1,2,3);
        l.stream().distinct().forEach(System.out::println);
    }
}
