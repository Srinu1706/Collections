package Comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Sort_by_Name {
    public static void main(String[] args) {
        String[] names = {"Srinivas", "Raj", "Kiran", "Abhi"};
        Comparator<String> comp= new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.length()>o2.length()){
                    return 1;
                }
                else if(o1.length()<o2.length()){
                    return -1;
                }
                else {
                    return 0;
                }
            }
        };
//        Collections.sort(comp);
        Arrays.sort(names,comp);
        System.out.println(Arrays.toString(names));
    }
}
