package TwoPointer;

import java.util.Arrays;

public class ThreeSumClosest {

    public static int threeSumClosest(int[] nums , int target){
        Arrays.sort(nums);
        int resultSum = 0;
        int minDiff = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length - 2; i++){
            int left = i+1;
            int right = nums.length - 1;

            while(left < right){
                int sum = nums[left] + nums[i] + nums[right];

                if(sum == target){
                    return target;
                }else if(sum > target){
                    right--;
                }else{
                    left++;
                }
                int toDiff = Math.abs(sum - target);
                if(toDiff < minDiff){
                    resultSum = sum;
                    minDiff = toDiff;
                }

            }
        }
        return resultSum;
    }
    public static void main(String[] args)
    {
        int[] arr = {-1,2,1,-4};
        System.out.println(threeSumClosest(arr, 1));
    }}
