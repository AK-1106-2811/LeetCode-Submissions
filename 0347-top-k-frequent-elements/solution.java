import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer>list = new ArrayList<>();
        int arr_new[] = new int[k];
        int counter = 0;

        for(int i = 0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        
        for(Map.Entry<Integer,Integer>e:map.entrySet())
        {
            list.add(e.getValue());
        }

        for(int i = 0;i<nums.length;i++)
        {
            if(counter<k)
            {
                int max = Collections.max(list);
                int maxKey = map.entrySet().stream()
        .filter(entry -> entry.getValue().equals(max))
        .map(Map.Entry::getKey)
        .findFirst()
        .orElse(null);

    // 3. Store the found key into your new array
    arr_new[counter] = maxKey;
    counter++;
                list.remove(Integer.valueOf(max));
                map.remove(maxKey);
            }
        }

        return arr_new;
    
    }
}
