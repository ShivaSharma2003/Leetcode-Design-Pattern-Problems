package String;

public class ValidPalindrome {

    static boolean validPalindrome(String str){
        int left = 0;
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        int right = cleaned.length() -1;
        System.out.println(cleaned);

        while(left < right){
            if(cleaned.charAt(left) == cleaned.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
        String str = " ";
        System.out.println(validPalindrome(str));
    }
}
