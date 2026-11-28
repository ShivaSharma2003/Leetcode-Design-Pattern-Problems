package DynamicProgramming;

public class MaximumLengthOfRepeatedSubarray {

    static int maximumLengthOfRepeatedSubarray(int[] nums1, int[] nums2){
        int[][] matrix = new int[nums1.length + 1][nums2.length + 1];
        int maxLength = Integer.MIN_VALUE;
        for(int i = 1; i <= nums1.length; i++){
            for (int j = 1; j <= nums2.length; j++){
                if(nums1[i - 1] == nums2[j - 1]){
                    matrix[i][j] = matrix[i - 1][j - 1] + 1;
                    maxLength = Math.max(maxLength , matrix[i][j]);
                }
            }
        }
        return maxLength;
    }
    public static void main(String[] args){
        int[] arr1 = {1,2,3,2,1};
        int[] arr2 = {3,2,1,4,7};
        System.out.println(maximumLengthOfRepeatedSubarray(arr1,arr2));
    }
}
