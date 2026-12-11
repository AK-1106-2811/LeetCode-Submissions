import java.util.*;
class Solution {
    public int[] rearrangeArray(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Integer> list_1 = new ArrayList<>();
        ArrayList<Integer> list_2 = new ArrayList<>();
        ArrayList<Integer> list_3 = new ArrayList<>();

        for(int i = 0;i<nums.length;i++)
        {
            list_1.add(nums[i]);
        }
        while(list_1.size() > 0)
        {
            list_2.clear();
            ArrayList<Integer> list_4 = new ArrayList<>(list_1);
            for(int i = 0;i<list_4.size();i++)
            {
            if(!list_2.contains(list_4.get(i)))
            {
                list_2.add(list_4.get(i));
                list_3.add(list_4.get(i));
                list_1.remove(list_4.get(i));
            }
            }
        }
        int nums_1[] = new int[list_3.size()];
        for(int i = 0;i<list_3.size();i++)
        {
            nums_1[i] = list_3.get(i);
        }
        return nums_1;

    }
}
