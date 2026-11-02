import java.util.*;
class Solution {
    public boolean isMonotonic(int[] nums) {
        String check_Array = Arrays.toString(nums);
        Arrays.sort(nums);
        if(Arrays.toString(nums).equals(check_Array))
        {
            return true;
        }
        String reverse_Sort = Arrays.toString(Arrays.stream(nums)
                     .boxed()
                     .sorted((a, b) -> b - a) // Or Collections.reverseOrder()
                     .mapToInt(Integer::intValue)
                     .toArray());
         if(reverse_Sort.equals(check_Array))
         {
            return true;
         }
         return false;
    }
}
