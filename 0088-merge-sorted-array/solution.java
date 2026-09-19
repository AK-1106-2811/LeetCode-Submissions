import java.util.Arrays;
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if(m==0)
        {
             System.out.println(nums2[0]);
        }
        for(int i =m;i<nums1.length;i++)
        {
            if(n>0) 
            {
               nums1[i] = nums2[i-m];
               n--;
            }
            else{
                break;
            }
        }

        // Fast Counting Sort for fixed LeetCode constraints (e.g., values from -10000 to 10000)
// Shift index by 10000 to safely map negative numbers without logic branching
int[] count = new int[20001]; 

// 1. Single-pass frequency mapping
for (int num : nums1) {
    count[num + 10000]++;
}

// 2. In-place rewrite of nums1 (No extra output array, no arraycopy)
int index = 0;
for (int i = 0; i < count.length; i++) {
    while (count[i] > 0) {
        nums1[index++] = i - 10000;
        count[i]--;
    }
}


        for(int o =0;o<nums1.length;o++)
        {
             System.out.println(nums1[o]) ;
        }
        
    }
}
