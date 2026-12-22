import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        int counter = 0;
        TreeMap<Character,Integer> map = new TreeMap<>();
        for(int i = 0;i<s.length();i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        int arr[] = new int[map.size()];
        int arr_sum = arr.length;
        if(map.size() <= k)
        {
            return 0;
        }
        int j = 0;
        for(Map.Entry<Character,Integer> e : map.entrySet())
        {
           arr[j] = e.getValue();
           j++;
        }
        int i = 0;
        Arrays.sort(arr);
        while(arr_sum > k)
        {
            counter = counter + arr[i];
            i++;
            arr_sum--;
        }
        return counter;
    }
}