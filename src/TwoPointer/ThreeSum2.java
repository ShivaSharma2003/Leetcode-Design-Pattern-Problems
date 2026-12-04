package TwoPointer;

import java.util.*;

public class ThreeSum2 {

    static List<List<Integer>> threeSum(int[] nums, int target){
        Arrays.sort(nums);
        Set<List<Integer>> result= new HashSet<>();

        for(int i =0; i < nums.length - 2; i++){
            int low = i+1;
            int high = nums.length - 1;

            while(low < high){
                int sum = nums[i] + nums[low] + nums[high];
                if(sum == target){
                    result.add(Arrays.asList(nums[i] , nums[low] , nums[high]));
                    low++;
                    high--;
                }else if(sum > target){
                    high--;
                }else{
                    low++;
                }
            }
        }
        return result.stream().toList();
    }

    public static void main(String[] args){
        int[] nums = {-1,0,1,2,-1,-4};
        int target = 0;
        System.out.println(threeSum(nums, target));
    }
}
