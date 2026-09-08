class Solution {
    public static int strStr(String haystack, String needle) {
        
            int data = haystack. indexOf(needle);
if(data!=-1)
{
    return data;
}
        else{
            
        
        return -1;}
            
        
        
    }

    public static void main(String args[])
    {
        String haystack = " Leetcode";
        String needle = "Leet";
        int result = strStr(haystack, needle);
         System.out.println(result);

    }
}
