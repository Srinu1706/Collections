package Comparator;

import java.util.Arrays;
import java.util.List;

public class Sort_By_DigitL {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(42, 23, 34, 35, 46, 47);
        l.sort((i1,i2)->(i2%10)-(i1%10));
        System.out.println(l);

    }
}
