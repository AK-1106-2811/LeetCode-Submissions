import java.util.*;
class Solution {
    public String mergeAlternately(String word1, String word2) {
        int size = Math.min(word1.length(),word2.length());
        StringBuilder sbr = new StringBuilder();
        

        for(int i = 0;i<size;i++)
        {
            sbr.append(word1.charAt(i));
            sbr.append(word2.charAt(i));
        }
        if(word1.length() == word2.length())
        {
            return sbr.toString();
        }
        if(word1.length()>word2.length())
        {
            sbr.append(word1.substring(size));
            return sbr.toString();
        }
        if(word1.length()<word2.length())
        {
            sbr.append(word2.substring(size));
            return sbr.toString();
        }
        return "";
        
    }
}
