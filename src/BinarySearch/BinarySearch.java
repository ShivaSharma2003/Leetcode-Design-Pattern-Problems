package BinarySearch;

public class BinarySearch {

    static int binarySearch(int[] arr, int target){
        int left = 0;
        int right = arr.length - 1;

        while(left <= right){
            int mid = right + left / 2;

            if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args){
        int[] arr = {-1,0,2,4,6,8};
        int target = 4;
        System.out.println(binarySearch(arr , target));
    }
}
