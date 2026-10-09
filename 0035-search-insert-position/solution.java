class Solution {
    public int searchInsert(int[] nums, int target) {
      int left = 0;
      int right = nums.length-1;
      int count = 0;
      while(left<=right)
      {
        int mid = (left+right)/2;
        if(nums[mid] == target)
        {
            count++;
            return mid;
        }
        else if(target>nums[mid])
        {
            left = mid+1;;
        }
        else{
            right = right - 1;
        }
      }
      left = 0;
      right = nums.length-1;
      if(count!=1)
      {
        if(nums[0]>target)
        {
            return 0;
        }
        if(nums[nums.length-1]<target)
        {
            return nums.length;
        }
        while(left<right)
        {
           int mid = (left+right)/2;
           if(nums[mid]>target)
           {
            if( mid-1>0 && nums[mid-1]<target)
            {
                return mid;
            }
            else
            {
                right--;
            }
           }
          if(nums[mid]<target)
           {
            if(mid+1<nums.length && nums[mid+1]>target)
            {
                return mid+1;
            }
            else
            {
                left++;
            }
           }
    }
}
return -1;
    }
}


