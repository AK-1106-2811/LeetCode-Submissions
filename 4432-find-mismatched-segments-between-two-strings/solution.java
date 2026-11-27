class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> list = new ArrayList<>();
        for(int i = 0;i<s1.length();i++)
        {
            if(s1.charAt(i) != s2.charAt(i))
            {
                int j = i;
                ArrayList<String> list_1 = new ArrayList<>();
                while(j<s1.length() && (s1.charAt(j) != s2.charAt(j)))
                {
                    j++;
                }
                
                list_1.add(s1.substring(i,j));
                list_1.add(s2.substring(i,j));
                list.add(list_1);
                i = j-1;
            }
            
        }
        return list;
        
    }
}
