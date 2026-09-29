import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int count = 0;
        int j = 0;

        HashMap<Character,Integer> map = new HashMap<>();

        if(s.length() == 1)
        {
            return 1;
        }
       
        map.clear();
        for(int i =0;i<s.length()-1;i++)
        {
            count = 0;

            j=i;
            while(((j)<s.length()) && (map.containsKey(s.charAt(j)) == false))
            {
                count++;
                map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
                j++;
            }
           
            map.clear();
            max = Math.max(max,count);
        }

        return max;
    }
}
