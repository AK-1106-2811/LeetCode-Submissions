import java.util.*;
class Solution {
    public int removeElement(int[] nums, int val) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int j =0;
        int c1 = 0;
        int []expectedNums = new int [nums.length];
        for(int i =0;i<nums.length;i++)
        {
            if(nums[i]!=val)
            {
                if(map.containsKey(nums[i]))
                {
                    map.put(nums[i],map.get(nums[i])+1);
                }

                else{
                    map.put(nums[i],1);
                }   
            }
            else{
                continue;
            }


        }

        for(Map.Entry<Integer,Integer> e : map.entrySet())
        {
            sum = sum + e.getValue();
            
        }

        for(int i =0;i<nums.length;i++)
        {
            if(nums[i]!=val)
            {
                nums[j] = nums[i];
                j++;
            }
            
        }
        return sum;
    }
}
