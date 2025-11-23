package Comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Lamba
{
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 5, 40, 25, 1);
        nums.sort((o1,o2)->(o2-o1));
        System.out.println(nums);

    }
}
