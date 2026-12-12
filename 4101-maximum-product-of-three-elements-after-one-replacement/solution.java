class Solution {
    public long maxProduct(int[] nums) {
        int max[] = new int[3];
        int current_max = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (map.get(nums[j]) > 0 && Math.abs(nums[j]) >= Math.abs(current_max)) {
                    current_max = nums[j];
                }
            }
            max[i] = current_max;
            map.put(current_max,map.get(current_max)-1);
            current_max = 0;
        }
        long prod = (long)(max[0]) * (long)(max[1]);
         if(prod > 0) {
             prod = prod * (long)1e5; }
              else if(prod < 0) {
                 prod = prod * (long)1e5 * (-1);
                  }
                  return prod;
    }
}

