package String;

import java.lang.reflect.Array;
import java.util.*;

public class GroupAnagrams {

    static String uniqueFrequencyKey(String str){
        int[] count = new int[26];
        for(char s: str.toCharArray()){
            count[s - 'a']++;
        }
        StringBuilder frequencyString = new StringBuilder();
        for(int i : count){
            frequencyString.append('a').append(i);
        }
        return frequencyString.toString();
    }

    static List<List<String>> groupAnagrams(String[] str){
        Map<String, List<String>> map = new HashMap<>();
        for(String s : str){
            String uniqueKey = uniqueFrequencyKey(s);

            if(map.containsKey(uniqueKey)){
                map.get(uniqueKey).add(s);
            }else{
                map.put(uniqueKey , new ArrayList<String>(Collections.singleton(s)));
            }
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args){
        String[] arr = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(groupAnagrams(arr));
    }
}
