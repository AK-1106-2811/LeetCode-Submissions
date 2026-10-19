import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) { // Modified two sum
        List<List<Integer>> list = new LinkedList<>();
        Arrays.sort(nums);
        if(nums[0] == 0 && nums[nums.length-1] == 0)
        {
            return List.of(Arrays.asList(0, 0, 0)); 
        }
        for(int i = 0;i<nums.length-2;i++)
        {
            if(nums[i]>0)
            {
                break;
            }
            int left = i+1;
            int right = nums.length-1;
            int sum = 0;
            
            while(left<right)
            {
                if(nums[left]+nums[right]+nums[i] == 0)
                {
                    ArrayList<Integer> list1 = new ArrayList<>();
                    list1.add(nums[left]);// Insert elements in list not indices
                    list1.add(nums[right]);
                    list1.add(nums[i]);
                    list.add(list1);
                    left++;
                    right--;
                }
                if(nums[left]+nums[right]+nums[i] > 0)
                {
                    right--;
                }
                if(nums[left]+nums[right]+nums[i] < 0)
                {
                    left++;
                }
            }
            
        }
        HashSet<List<Integer>> set = new HashSet<>(list);//To remove duplicates
        List<List<Integer>> list_new = new ArrayList<>(set);
        return list_new;   
    }
}
