package TwoPointer;

public class ValidPalindrome {

    public static boolean validPalindrome(String s){
        if(s.length() < 2){
            return false;
        }
        for(int i=0; i< s.length(); i++){
            int left = i;
            int right = s.length() -1;

            if(s.charAt(left) == s.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
        }
    return true;
    }

    public static void main(String[] args){
        String s = "tab a cat";
        System.out.println(validPalindrome(s));
    }
}
