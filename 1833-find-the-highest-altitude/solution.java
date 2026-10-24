import java.util.*;
class Solution {
    public int largestAltitude(int[] gain) {
        for(int i = 1;i<gain.length;i++)
        {
            gain[i] = gain[i] + gain[i-1];
        }
        Arrays.sort(gain);
        if(gain[gain.length-1]<0)
        {
            return 0;
        }
        return gain[gain.length-1];
    }
}
