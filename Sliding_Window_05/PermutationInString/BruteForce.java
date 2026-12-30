package Sliding_Window_05.PermutationInString;

import java.util.Arrays;

public class BruteForce {
    public static boolean permutationInString(String s1,String s2){
        int k=s1.length();
        if(k > s2.length()){
            return false;
        }
        int[] s1count=new int[26];
        for(int i=0;i<k;i++){
            s1count[s1.charAt(i)- 'a']++;
        }
        for(int i=0;i<=s2.length()-k;i++){
            int[] windowcount=new int[26];
            for(int j=i;j<i+k;j++){
                windowcount[s2.charAt(j) - 'a']++;
            }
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
