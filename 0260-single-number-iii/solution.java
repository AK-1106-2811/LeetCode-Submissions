import java. util. *;
class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap <Integer,Integer> map = new HashMap<>();
        int nums1[] = new int [2];
        int c = 0;
   
        for(int i = 0;i< nums.length;i++)
        {
            if(map.containsKey(nums[i])) 
            {
                map.put(nums[i],map.get(nums[i])+1);
            }
            else
            {
                map.put(nums[i],1) ;
            }
        }
        
        for(Map.Entry<Integer,Integer> e : map.entrySet())
        {
            if(e.getValue() == 1 && c<3)
            {
                nums1[c] = e.getKey();
                c++;
            }
            
            }
            return nums1;
    }
}
