import java.util.*;
class Solution {
    public boolean isAnagram(String s, String t) {
        int counter = 0;
        int i1 = 0;
        if(s.length()!=t.length())
        {
            return false;
        }
        char arr1[] = new char[s.length()];
        char arr2[] = new char[s.length()];

        for(int i = 0;i<s.length();i++)
        {
            arr1[i] = s.charAt(i);
            arr2[i] = t.charAt(i);
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        while(i1<s.length())
        {
            if(arr1[i1]!=arr2[i1])
            {
                counter++;
                break;
            }
            i1++;
        }

        if(counter>0)
        {
            return false;
        }

        return true;
    }
}
