package TwoPointer;

public class RemoveElement {

    static int removeElement(int[] nums, int k){
        int left = 0;
        for(int num : nums){
            if(num != k){
                nums[left] = num;
                left++;
            }
        }
        return left;
    }
    public static void main(String[] args){
        int[] arr = {0,1,2,2,3,0,4,2};
        System.out.println(removeElement(arr , 2));
    }
}
