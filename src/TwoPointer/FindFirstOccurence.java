package TwoPointer;

public class FindFirstOccurence {

    static int findFirstOccurence(String str, String target){
        int left=0;
        int right = target.length();
        int length = str.length();
        while(right < length){
            if(!str.substring(left, right).equals(target)){
                left++;
                right++;
            }else{
                return left;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        System.out.println(findFirstOccurence("leetcode" , "leeto"));
    }
}
