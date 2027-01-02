package Sliding_Window_05.LongestRepeatingCharacterReplacement;

public class BruteForce {
    public static int charReplacement(String s,int k){
        int maxLength=0;
        for(int i=0;i<s.length();i++){
            int[] freq=new int[26];
            int maxFreq=0;
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                freq[ch - 'A']++;
                maxFreq=Math.max(maxFreq, freq[ch - 'A']);
                int windowsize=j-i+1;
                int replacement=windowsize-maxFreq;
                if(replacement <= k){
                    maxLength=Math.max(maxLength, windowsize);
                }
                else{
                    break;
                }

            }
        }
        return maxLength;
    }
    public static void main(String[] args) {
        String s="AABABBA";
        int k=1;
        System.out.println(charReplacement(s, k));
    }
    
}
