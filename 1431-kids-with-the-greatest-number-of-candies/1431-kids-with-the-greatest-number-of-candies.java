import java.util.*;
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int copy_candies[] = new int[candies.length];
        for(int i = 0;i<candies.length;i++)
        {
            copy_candies[i] = candies[i];
        }
        Arrays.sort(candies);
        ArrayList<Boolean> list = new ArrayList<>();
        for(int i = 0;i<candies.length;i++)
        {
            if(copy_candies[i] + extraCandies >= candies[candies.length-1])
            {
                list.add(true);
            }
            else
            {
                list.add(false);
            }
        }
        return list;
    }
}
