package TwoPointer;

import java.util.*;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();

        for (int i = 0; i < nums.length - 2; i++){
            int left = i+1;
            int right = nums.length - 1;
            while(left < right){
                int sum = nums[left] + nums[i] + nums[right];
                if(sum == 0){
                    result.add(Arrays.asList(nums[left] , nums[i] , nums[right]));
                    left++;
                    right--;
                }else if(sum > 0){
                    right--;
                }else{
                    left++;
                }
            };
        };
        return new ArrayList<>(result);
    };

        public static void main (String[]args){
            int[] arr = {-1, 0, 1, 2, -1, -4};
            System.out.println(threeSum(arr));
        }
    }
