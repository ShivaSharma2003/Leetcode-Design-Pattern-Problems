package TwoPointer;

public class LongestPalindromeString {

    public static String longestPalindromeString(String str){
        String LPS = "";
        for (int i=1; i < str.length(); i++){
//          For Odd Length
            int low = i;      // babad  low -> a || high -> a
            int high = i;

            while(str.charAt(low) == str.charAt(high)){
                low--;         // babad  low -> b || high -> b  // babad    low -> -1 || high -> a
                high++;

                if(low == -1 || high == str.length()){          // low -> -1 || high -> a
                    break;
                }
            }

            String palindrome =  str.substring(low+1 , high);   // palindrome = low+1 || high = bab
            if(palindrome.length() > LPS.length()){             // "" < bab ==> LPS = bab
                LPS = palindrome;
            }


//          for Even Length

            low = i-1;           // babad low -> b || high -> a
            high = i;

            while(str.charAt(low) == str.charAt(high)){
                low--;
                high++;

                if(low == -1 || high == str.length()){
                    break;
                }
            }

            palindrome =  str.substring(low+1 , high);   // palindrome = low+1 || high = bab
            if(palindrome.length() > LPS.length()){             // "" < bab ==> LPS = bab
                LPS = palindrome;
            }
        }
        return LPS;
    }

    public static void main(String[] args){
        String s = "babad";
        System.out.println(longestPalindromeString(s));
    }
}
