class Solution {
    public String replaceDigits(String s) {
        String str = "";
        for(int i = 0;i<s.length();i++)
        {
            if(i % 2 == 0)
            {
                str = str + s.charAt(i);
            }
            else
            {
                str = str + (char)(s.charAt(i-1) + s.charAt(i) - '0');
            }
        }
        return str;
    }
}
