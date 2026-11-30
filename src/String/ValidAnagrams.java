package String;

public class ValidAnagrams {
    static String uniqueFrequencyString(String s){
        int[] count = new int[26];
        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }

        StringBuilder frequencyString = new StringBuilder();
        char c = 'a';
        for(int i : count){
            frequencyString.append(c).append(i);
        }
        return frequencyString.toString();
    }
    static boolean validAnagrams(String s, String t){
        return uniqueFrequencyString(s).equals(uniqueFrequencyString(t));
    }

    public static void main(String[] args){
        String s = "anagram";
        String t = "nagaram";
        System.out.println(validAnagrams(s,t));
    }
}
