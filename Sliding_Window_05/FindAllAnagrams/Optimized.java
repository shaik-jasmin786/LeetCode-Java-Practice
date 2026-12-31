package Sliding_Window_05.FindAllAnagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Optimized {
    public static List<Integer> findAnagram(String s,String p){
        List<Integer> result=new ArrayList<>();
        int k=p.length();
        if(k > s.length()){
            return result;
        }
        int pcount[]=new int[26];
        int wordCount[]=new int[26];
        for(int i=0;i<k;i++){
            pcount[p.charAt(i) - 'a']++;
            wordCount[p.charAt(i) - 'a']++;
        }
        if(Arrays.equals(pcount, wordCount)){
            result.add(0);
        }
        for(int right=k;right<s.length();right++){
            char removechar=s.charAt(right-k);
            char addchar=s.charAt(right);

            wordCount[removechar - 'a']--;
            wordCount[addchar - 'a']++;

            if(Arrays.equals(pcount, wordCount)){
                result.add(right-k+1);
            }
        }
        return result;
    }
    public static void main(String[] args) {
         String s = "cbaebabacd";
        String p = "abc";
        System.out.println(findAnagram(s, p));
    }
    
}
