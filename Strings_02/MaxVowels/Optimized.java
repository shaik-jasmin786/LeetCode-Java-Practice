package Strings_02.MaxVowels;

public class Optimized {
    public static int maxVowels(String s,int k){
        int count=0;
        for(int i=0;i<k;i++){
            
            if(isVowel(s.charAt(i))){
                count++;
            }
        }
        int maxcount=count;
        for(int i=k;i<s.length();i++){
            if(isVowel(s.charAt(i-k))){
                count--;
            }
            if(isVowel(s.charAt(i))){
                count++;
            }
            maxcount=Math.max(maxcount, count);
        }
        return maxcount;    
    } 
    public static boolean isVowel(char ch){
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u';

        
    }
    public static void main(String[] args) {
        String s="abciiidef";
        int k=3;
        System.out.println(maxVowels(s,k));
    }
}
