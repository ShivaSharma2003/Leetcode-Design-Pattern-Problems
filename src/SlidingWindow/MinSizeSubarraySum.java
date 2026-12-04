package SlidingWindow;

public class MinSizeSubarraySum {

    static int minSizeSubarraySum(int[] nums, int target){
        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;

        for(int right = 0; right < nums.length; right++){
            sum = sum + nums[right];
            while(sum >= target){
             minLength = Math.min(minLength , right - left + 1);
             sum = sum - nums[left];
             left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args){
        int[] arr = {1,4,4};
        int target = 4;

        System.out.println(minSizeSubarraySum(arr , target));
    }
}
