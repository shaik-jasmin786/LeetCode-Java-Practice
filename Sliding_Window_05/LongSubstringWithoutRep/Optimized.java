package Sliding_Window_05.LongSubstringWithoutRep;

import java.util.HashSet;

public class Optimized {
    public static int longestSubstring(String s){
        HashSet<Character> set=new HashSet<>();
        int left=0; int maxlength=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;    
            }
            set.add(ch);
            int length=right-left+1;
            maxlength=Math.max(maxlength, length);
        }
        return maxlength;
    }
    public static void main(String[] args) {
        String s="pwwkew";
        System.out.println(longestSubstring(s));
    }
    
    
}
