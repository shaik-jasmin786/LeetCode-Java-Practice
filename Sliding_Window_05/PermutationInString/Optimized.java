package Sliding_Window_05.PermutationInString;

import java.util.Arrays;

public class Optimized {
    public static boolean permutationInString(String s1,String s2){
        int k=s1.length();
        if(k > s2.length()){
            return  false;
        }
        int[] s1count=new int[26];
        int[] windowcount=new int[26];
        for(int i=0;i<k;i++){
            s1count[s1.charAt(i) - 'a']++;
            windowcount[s2.charAt(i) - 'a']++;
        }
        if(Arrays.equals(s1count, windowcount)){
            return true;
        }
        for(int right=k;right<s2.length();right++){
            char removechar=s2.charAt(right-k);
            char addchar=s2.charAt(right);

            windowcount[removechar - 'a']--;
            windowcount[addchar - 'a']++;

            if(Arrays.equals(s1count, windowcount)){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String s1="ab";
        String s2="eidbaooo";
        System.out.println(permutationInString(s1, s2));
    }
    
}
