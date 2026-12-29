package Sliding_Window_05.LongSubstringWithoutRep;

import java.util.HashSet;

public class BruteForce {
    public static int longestSubstring(String s){
        int maxlength=0;
        for(int i=0;i<s.length();i++){
            HashSet<Character> set=new HashSet<>();
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(set.contains(ch)){
                    break;
                }
                set.add(ch);
                int length=j-i+1;
                maxlength=Math.max(maxlength, length);
            }
        }
        return maxlength;
    }
    public static void main(String[] args) {
        String s= "pwwkew";
        System.out.println(longestSubstring(s));
    }
    
}
