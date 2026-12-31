package Sliding_Window_05.FindAllAnagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BruteForce {
    public static List<Integer> findAngaram(String s,String p){
        List<Integer> result=new ArrayList<>();
        int k=p.length();
        if(k > s.length()){
            return result;
        }
        int[] pcount=new int[26];

        for(int i=0;i<k;i++){
            pcount[p.charAt(i) - 'a']++;
        }

        for(int i=0;i<=s.length()-k;i++){
            int[] wordCount=new int[26];
            for(int j=i;j<i+k;j++){
                wordCount[s.charAt(j) - 'a']++;
            }
            if(Arrays.equals(pcount, wordCount)){
                result.add(i);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";
        System.out.println(findAngaram(s, p));
    }
    
}
