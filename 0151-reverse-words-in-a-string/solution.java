import java.util.*;
class Solution {
    public String reverseWords(String s) {
        Stack<String> stack = new Stack<>();
        StringBuilder sbr = new StringBuilder(s);
         String newsbr = sbr.toString().trim();
        StringBuilder sbr_tracker = new StringBuilder();
        StringBuilder sbrnew = new StringBuilder();


        for(int i = 0;i<newsbr.length();i++)
        {
            if(newsbr.charAt(i) == ' ')
            {
                if(sbr_tracker.length()>0)
                {
                stack.push(sbr_tracker.toString());
                sbr_tracker.setLength(0);
            }}
            else
            {sbr_tracker.append(newsbr.charAt(i));}
        }
        stack.push(sbr_tracker.toString());


        while(!stack.isEmpty())
        {
            sbrnew.append(stack.pop());
            if(stack.isEmpty()!=true)
            {
            sbrnew.append(" ");
            }
        }

        return sbrnew.toString();
    }
}
