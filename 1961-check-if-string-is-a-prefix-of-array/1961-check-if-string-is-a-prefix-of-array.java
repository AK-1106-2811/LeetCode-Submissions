class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sbr = new StringBuilder();
        for(int i = 0;i<words.length;i++)
        {
            sbr.append(words[i]);
            if(sbr.toString().equals(s))
            {
                return true;
            }
        }
        return false;
    }
}