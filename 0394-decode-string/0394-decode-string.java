import java.util.*;
class Solution {
    public String decodeString(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) != ']')
            {
            stack.push(s.charAt(i));
            }
            else
            {
                String str = "";
                while(stack.peek() != '[')
                {
                    str = stack.peek() + str; //Prepending
                    stack.pop();
                }
                stack.pop();
                String k = "";
                while( (!stack.isEmpty()) && Character.isDigit(stack.peek()))
                {
                    k = stack.peek() + k; //Prepending
                    stack.pop();
                }
                for(int j = 0;j<Integer.valueOf(k);j++)
                {
                    for(int idx = 0;idx<str.length();idx++)
                    {
                        stack.push(str.charAt(idx));
                    }
                }
            }
        }
                StringBuilder sbr = new StringBuilder();
                while(!stack.isEmpty())
                {
                    sbr.append(stack.pop());
                }
                return sbr.reverse().toString();

            }
        }
    