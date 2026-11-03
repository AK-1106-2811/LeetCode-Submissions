import java.util.*;
class Solution {
    public int minMoves(int[] nums) {
        int counter = 0;
        Arrays.sort(nums);
        for(int i = 0;i<nums.length;i++)
        {
            int count = 0;
            while(nums[i] != nums[nums.length-1])
            {
                nums[i] = nums[i] + 1;
                count++;
            }
            counter = counter + count;
        }
        return counter;
    }
}
