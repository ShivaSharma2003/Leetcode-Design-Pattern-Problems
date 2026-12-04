package TwoPointer;

import java.util.Arrays;

public class ThreeSumClosest2 {

    public static int threeSumClosest(int[] nums, int target){
        Arrays.sort(nums);
        int minDifference = Integer.MAX_VALUE;
        int resultSum = 0;
        for(int i = 0; i < nums.length - 2; i++){
            int left = i+1;
            int right = nums.length - 1;

            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == target){
                    return sum;
                }else if(sum > target){
                    right--;
                }else{
                    left++;
                }
                int difference = Math.abs(sum - target);
                if(minDifference > difference){
                    minDifference = difference;
                    resultSum = sum;
                }
            }
        }
        return resultSum;

    }

    public static void main(String[] args){
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int target = 1;
        System.out.println(threeSumClosest(arr , target));
    }
}
