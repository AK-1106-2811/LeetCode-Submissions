import java.util.*;
class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        ArrayList<String> list = new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        String str = paragraph.toLowerCase();
        String topKey = " ";
        String words[] = paragraph.toLowerCase().split("[^a-z]+");

        for(int i = 0;i<words.length;i++)
        {
            map.put(words[i],map.getOrDefault(words[i],0)+1);

        }
        for(int i = 0;i<banned.length;i++)
        {
            list.add(banned[i]);
        }
        while(true)
        {
             topKey = map.entrySet()
                   .stream()
                   .max(Map.Entry.comparingByValue())
                   .map(Map.Entry::getKey)
                   .orElse("XOXO1234");
                   if(list.contains(topKey))
                   {
                    map.remove(topKey);
                   }
                   else{
                    return topKey;
                   }
                   if(topKey.equals("XOXO1234"))
                   {
                    break;
                   }
        }
        return topKey;
    }
}
