package Comparator;
import java.util.Arrays;
import java.util.List;
public class Lambda_biggest_Number {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 5, 40, 25, 1);
        nums.sort((e1,e2)->(e2-e1));
        System.out.println(nums);
    }
}
