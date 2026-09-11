class Solution {
    public int lengthOfLastWord(String s) {
        StringBuilder str = new StringBuilder(s);
        String str1 = str.toString().trim();
        StringBuilder strnew = new StringBuilder();
        int j = str1.length()-1;

        
       
            while(j>= 0 && str1.charAt(j) != ' ')
            {
                strnew.append(str1.charAt(j));
                j--;  
            }

            

        
         return strnew.length();
        
    }
}
