class Solution {
    public int strStr(String haystack, String needle) {
        String str = "";
        int k = needle.length();
        if(haystack.indexOf(needle) != -1)
        {
            return haystack.indexOf(needle);
        }
        else
        {
            return -1;
        }
    }
}
