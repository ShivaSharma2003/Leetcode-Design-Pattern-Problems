package TwoPointer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] twoSum(int[] num, int target){
        Map<Integer, Integer> map = new HashMap<Integer,Integer>();
        for(int i = 0; i < num.length; i++ ){
            int needMore = target - num[i];
            if(map.containsKey(needMore)){
                return new int[] {map.get(needMore), i};
            }else{
                map.put(num[i], i);
            }
        }
        return new int[] {};
    }
    public static void main(String[] args){
        int[] nums = {3,2,4};
        System.out.println(Arrays.toString(twoSum(nums, 6)));
    }
}
