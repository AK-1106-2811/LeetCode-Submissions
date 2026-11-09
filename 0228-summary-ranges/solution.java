
class Solution {
    public List<String> summaryRanges(int[] nums) {
        ArrayList<String> list = new ArrayList<>();
        if(nums.length == 0)
        {
            return list;
        }
        if(nums.length == 1)
        {
            list.add(nums[0] + "");
            return list;
        }
        for(int i = 0;i<nums.length;i++)
        {
            int checker = 0;
            int j = i;
            while(i+1<nums.length && nums[i] + 1 == nums[i+1])
            {
                i++;
                checker++;
            }
            if(checker>0)
            {
            list.add(nums[j] + "->" + nums[i]);
            }
            else{
                list.add(nums[i] + "");
            }

        }
        return list;
    }
}
