package SlidingWindow;

public class LongestRepeatingCharacterReplacement {

    static int longestRepeatingCharacterReplacement(String str , int k){
        int[] freq = new int[26];
        int maxLength = 0;
        int maxFreq = 0;
        int left = 0;

        for(int right = 0; right < str.length(); right++){
            char ch = str.charAt(right);
            freq[ch-'A']++;
            int window = right - left + 1;
            maxFreq = Math.max(maxFreq , freq[ch - 'A']);
            if(window - maxFreq > k){
                freq[str.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength , right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args){
        String str = "AABABBA";
        int k = 1;

        System.out.println(longestRepeatingCharacterReplacement(str , k));
    }
}
