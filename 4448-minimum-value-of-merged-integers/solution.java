class Solution {
    public int minMergedInteger(int[] nums) {
        int nums_1[] = new int[(nums.length)/2];
        StringBuilder sbr = new StringBuilder();
        int counter = 0;
        for(int i = 0;i<nums.length;i = i+2)
        {
            sbr.append(nums[i]);
            sbr.append(nums[i+1]);
            nums_1[counter] = Integer.valueOf(sbr.toString());
            counter++;
            sbr.setLength(0);
        }
        Arrays.sort(nums_1);
        return nums_1[0];
    }
}
