package SlidingWindow;

public class MinimumSizeSubarraySum {

    static int minimumSizeSubArraySum(int target , int[] nums){
        int minLength = Integer.MAX_VALUE;
        int low = 0;
        int sum = 0;
        for(int high = 0; high < nums.length; high++){
            sum += nums[high];
            while(sum >= target){
                minLength = Math.min(minLength, high - low + 1);
                sum -= nums[low++];
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args){
        int[] arr = {2,3,1,2,4,3};
        int target = 7;
        System.out.println(minimumSizeSubArraySum(target , arr));
    }
}
