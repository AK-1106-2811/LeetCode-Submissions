import java.util.*;
class Solution {
    public static boolean isPalindrome(String s) {
        s = s.replaceAll("\\s+", "");
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]","");

        return isBoolean(s);}

        public static boolean isBoolean(String str)
        {
            if(str.length()<=1)
            {
                return true;
            }

            if(str.charAt(0)!=str.charAt(str.length()-1))
            {
                return false;
            }

            return isBoolean(str.substring(1,str.length()-1));
        }
    }

