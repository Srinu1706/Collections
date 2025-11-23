package Comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Comp {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 3, 50, 23, 1);
        Comparator <Integer> compe= new Comparator<Integer>() {
            @Override
            public int compare(Integer e1, Integer e2) {
                if (e1<e2){
                    return 1;
                }
                else if(e1>e2) {
                    return -1;
                }
                else {
                    return 0;
                }
            }
        };
        nums.sort(compe);
        System.out.println(nums);
    }
}
