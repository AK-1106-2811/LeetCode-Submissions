import java.util.*;
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0;i<nums.length;i++)
        {
            set1.add(nums[i]);
        }
        for(int i = 1;i<=nums.length;i++)
        {
            set2.add(i);
        }
        for(int i = 1;i<=nums.length;i++)
        {
            if(!(set1.contains(i)) && set2.contains(i))
            {
                list.add(i);
            }
        }
        return list;

    }
}
