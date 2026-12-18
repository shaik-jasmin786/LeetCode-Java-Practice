package Strings_02.ValidAnagram;

import java.util.Arrays;

public class BruteForce {
    public static  boolean isAnagram(String s,String t){
        s=s.toLowerCase();
        t=t.toLowerCase();

        if(s.length()!=t.length()){
            System.out.println("Length must be equal");
            return false;
        }
        
        char[] c1=s.toCharArray();
        char[] c2=t.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1, c2);

    }
    public static void main(String[] args) {
        String s="anagram";
        String t="nagaram";
        boolean res=isAnagram(s,t);
        System.out.println(res);

    }
    
}
