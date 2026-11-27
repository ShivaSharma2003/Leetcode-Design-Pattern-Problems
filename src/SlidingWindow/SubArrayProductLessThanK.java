package SlidingWindow;

public class SubArrayProductLessThanK {

    static int subArrayProductLessThanK(int[] nums, int k){
        int left=0;
        int product = 1;
        int result = 0;
        for(int i=0; i < nums.length; i++){
            product = product * nums[i];
            while(product >= k){
                product = product / nums[left];
                left++;
            }
            result = result + (i - left + 1);
        }
        return result;
    }

    public static void main(String[] args){
        int[] arr = {10,5,2,6};
        int target = 100;
        System.out.println(subArrayProductLessThanK(arr , target));
    }
}
