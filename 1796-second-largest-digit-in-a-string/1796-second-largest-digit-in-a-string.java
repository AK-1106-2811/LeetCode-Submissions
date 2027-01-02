import java.util.*;
class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        int check = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                check++;
                set.add(s.charAt(i) - '0');
            }
        }
        if(check > 0)
        {
            Iterator<Integer> it = set.iterator();
            while(it.hasNext())
            {
                list.add(it.next());
            }
        Collections.sort(list);
        if(list.get(0) == list.get(list.size()-1))
        {
            return -1;
        }
        else
        {
            return list.get(list.size()-2);
        }
        }
        else
        {
            return -1;
        }
    }
}