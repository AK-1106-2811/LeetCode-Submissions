class Solution {
    public int maximum69Number (int num) {
        StringBuilder sbr = new StringBuilder();
        String s = String.valueOf(num);
        int count = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == '6' && count <1)
            {
                sbr.append("9");
                count++;
            }
            else
            {
                sbr.append(s.charAt(i));
            }
        }
        return Integer.valueOf(sbr.toString());
    }
}
