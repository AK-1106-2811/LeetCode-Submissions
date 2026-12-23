import java.util.*;
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++)
        {
            list.add(nums[i]);
        }
        int curr_diff = Integer.MAX_VALUE;
        int min_diff = Integer.MAX_VALUE;
        for(int i = 0;i<nums.length;i++)
        {
            Collections.sort(list);
        int selected = nums[i];
        list.remove(Integer.valueOf(nums[i]));    
        int left = 0;
        int right = list.size()-1;
        while(left < right)
        {
            if(list.get(left) + list.get(right) + selected < target)
            {
                curr_diff = list.get(left) + list.get(right) + selected;
                left++;
            }
            else if(list.get(left) + list.get(right) + selected > target)
            {
                curr_diff = list.get(left) + list.get(right) + selected;
                right--;
            }
            else
            {
                return list.get(left) + list.get(right) + selected;
            }
            if(min_diff > Math.abs(curr_diff-target))
            {
                map.put(Math.abs(curr_diff-target),curr_diff);
            }
            min_diff = Math.min(min_diff,Math.abs(curr_diff-target));
        }
        list.add(selected);
    }
    return map.get(min_diff);
    }
}