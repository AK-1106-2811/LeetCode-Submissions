class Solution {
    public static String reverse(String str)
    {
        StringBuilder sbr = new StringBuilder(str);
        return sbr.reverse().toString();
    }


    public static String reverseWords(String s) {
        StringBuilder sbrnew = new StringBuilder();
        StringBuilder sbrnew1 = new StringBuilder();
        String str = "";

        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i)==' ')
            {
                str = str + reverse(sbrnew1.toString()) +" ";
                sbrnew1.setLength(0);
            }
            else
            {sbrnew1.append(s.charAt(i));}
        }
        str = str + reverse(sbrnew1.toString());


        return str;
    }
}
