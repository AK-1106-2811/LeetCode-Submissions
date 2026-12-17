class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        int nums_1[] = new int[set.size()];
        int idx = 0;
for (int num : set) {
    nums_1[idx++] = num;
}
        Arrays.sort(nums_1);
        List<List<Integer>> list_1 = new ArrayList<>();
        int left = lower;
        int right = lower;
        int i = 0;
        int counter = 0;
        while(i<nums_1.length && lower > nums_1[i])
        {
            i++;
        }
        while(left <= upper && right <= upper && i < nums_1.length)
        {
            if(right == nums_1[i])
            {
                if(left != right)
                {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(left);
                    list.add(right-1);
                    list_1.add(list);
                    counter++;
                }
                while(i < nums_1.length && right == nums_1[i])
                {
                    right++;
                    i++;
                }
                left = right;
            }
            else
            {
            right = Math.min(nums_1[i], upper + 1); 
            }
            
        }
        if(left <= upper)
        {
            ArrayList<Integer> list = new ArrayList<>();
            list.add(left);
            list.add(upper);
            list_1.add(list);
        }
        
        return list_1;
    }
}
