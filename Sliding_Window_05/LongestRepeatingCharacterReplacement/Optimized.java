package Sliding_Window_05.LongestRepeatingCharacterReplacement;

public class Optimized {
    public static int charReplacement(String s, int k){
        int left=0;int maxLength=0;
        int []freq=new int[26];
        int maxFreq=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            freq[ch - 'A']++;
            maxFreq=Math.max(maxFreq, freq[ch - 'A']);
            int windowsize=right-left+1;
            if(windowsize-maxFreq > k){
                freq[s.charAt(left) -'A']--;
                left++;
            }
            windowsize=right-left+1;
            maxLength=Math.max(maxLength, windowsize);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        String s="AABABBA";
        int k=1;
        System.out.println(charReplacement(s, k));
    }
}
