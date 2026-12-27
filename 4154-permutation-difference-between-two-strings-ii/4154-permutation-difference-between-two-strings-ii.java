import java.util.*;
class Solution {
    public long findPermutationDifference(String s, String t) {
        TreeMap<Character,ArrayList<Integer>> map1 = new TreeMap<>();
        TreeMap<Character,ArrayList<Integer>> map2 = new TreeMap<>();
        long cost = 0;
        for(int i = 0;i<s.length();i++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            if(map1.containsKey(s.charAt(i)))
            {
                list = map1.get(s.charAt(i));
                list.add(i);
                map1.put(s.charAt(i),list);
            }
            else
            {
                list.add(i);
            map1.put(s.charAt(i),list);
            }
        }
        for(int j = 0;j<t.length();j++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            if(map2.containsKey(t.charAt(j)))
            {
                list = map2.get(t.charAt(j));
                list.add(j);
                map2.put(t.charAt(j),list);
            }
            else
            {
                list.add(j);
            map2.put(t.charAt(j),list);
            }
        }
        for(Map.Entry<Character,ArrayList<Integer>> e: map1.entrySet())
        {
            ArrayList<Integer> list_1 = map2.get(e.getKey());
            for(int i = 0;i<e.getValue().size();i++)
            {
                cost = cost + (long)Math.abs((long)e.getValue().get(i) - list_1.get(i));
            }
        }
        return cost;

    }
}