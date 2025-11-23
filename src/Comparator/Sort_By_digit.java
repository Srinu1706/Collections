package Comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sort_By_digit {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(42, 23, 34, 35, 46, 47);
       Comparator<Integer> comparator = (o1, o2) -> {
            if (o1 % 10 > o2 % 10) {
              return 1;
            } else if (o1 % 10 < o2 % 10) {
                return -1;
            } else {
                return 0;
            }


        };
        l.sort(comparator);
        System.out.println(l);

        }
    }

