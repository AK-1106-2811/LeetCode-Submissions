import java.util.*;
class Solution {
    public int findContentChildren(int[] g, int[] s) {
        if(s.length == 0)
        {
            return 0;
        }
        Arrays.sort(g);
        Arrays.sort(s);
        int j = s.length-1;
        int counter = 0;
        for(int i = g.length-1;i>=0;i--)
        {
            if(s[j] >= g[i])
            {
                counter++;
                j--;
            }
            if(j == -1)
            {
                break;
            }
        }
        return counter;
    }
}
