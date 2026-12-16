import java.util.*;
class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        int k = set.size();
        ArrayList<Integer> list = new ArrayList<>(set);
        list.sort(Comparator.naturalOrder());
        for(int i =0;i<list.size();i++)
        {
            nums[i] = list.get(i);
        }

        return k;
        
    }
}
