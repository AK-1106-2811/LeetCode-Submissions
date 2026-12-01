import java.util.*;
class Solution {
    public int countValidStrings(int n, int k) {
        int prod = 26;
        HashSet<Integer> set = new HashSet<>();
        
            for(int i = 1;i<k;i++)
            {
                prod = (int)((1L * prod * 26) % (1e9 + 7));
            }
            for(int i = k;i<n;i++)
            {
                prod = (int)((1L * prod * 25) % (1e9 + 7));
            }

        return prod;

    }
}
