class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int max = 0;
        int current = 0;
        while(left<right)
        {
            current = Math.min(height[left],height[right])*(right-left);
            max = Math.max(max,current);
            if(height[right]>height[left])
            {
                left++;
                current = Math.min(height[left],height[right])*(right-left);
            }
            max = Math.max(max,current);
            if(height[left]>height[right])
            {
                right--;
                current = Math.min(height[left],height[right])*(right-left);
            }
            max = Math.max(max,current);
            if(height[left] == height[right])
            {
                
                current = height[left]*(right-left);
                max = Math.max(max,current);
                left++;

            }            
        }

        return max;
        
    }
}
