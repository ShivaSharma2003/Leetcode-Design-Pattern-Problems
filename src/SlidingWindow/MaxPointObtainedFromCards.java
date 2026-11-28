package SlidingWindow;

public class MaxPointObtainedFromCards {

    static int maxPointObtainFromCards(int[] nums, int k){
        int leftSum=0;
        int rightSum=0;
        int rightIndex = nums.length -1;
        int maxSum = 0;

        for(int i=0; i < k; i++){
            leftSum += nums[i];
        }
        maxSum = leftSum;

        for(int i = k-1; i >= 0; i--){
            leftSum -= nums[i];
            rightSum += nums[rightIndex--];
            maxSum = Math.max(maxSum, rightSum+leftSum);
        }
        return maxSum;
    }
    public static void main(String[] args){
        int[] arr = {100,40,17,9,73,75};
        int target = 3;
        System.out.println(maxPointObtainFromCards(arr , target));
    }
}
