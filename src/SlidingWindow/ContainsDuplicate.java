package SlidingWindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ContainsDuplicate {

    static boolean containsDuplicateWithHashMap(int[] nums , int k){
        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0; i< nums.length; i++){
            if(map.containsKey(nums[i]) && (i - map.get(nums[i]) <= k)){
             return true;
            }else {
                map.put(nums[i] , i);
            }
        }
        return false;
    }

    static boolean containDuplicateWithHashSet(int[] nums, int k){
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!set.add(nums[i])) {
                return true;
            }
            if (set.size() > k) {
                set.remove(nums[i-k]);
            }
        }
        return false;
    }
    public static void main(String[] str){
        int[] arr = {1,0,1,1}; int k= 1;
        System.out.println(containsDuplicateWithHashMap(arr , k));
        System.out.println(containDuplicateWithHashSet(arr , k));
    }
}
