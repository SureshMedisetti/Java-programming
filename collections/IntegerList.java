package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntegerList {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums = Arrays.asList(4,3,2,5,7,3,8,5);
        int sum = 0;
        for(Integer num : nums){
            sum += (int) num;
        }
        System.out.println(sum);
    }
}
