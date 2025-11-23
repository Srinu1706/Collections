package Comparator;

import java.util.Arrays;
import java.util.List;

public class Lambda2_String_Length {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "dog", "banana", "cat");
        list.sort((e1,e2)->(e1.length())-e2.length());
        System.out.println(list);
    }
}
