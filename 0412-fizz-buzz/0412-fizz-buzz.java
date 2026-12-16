import java.util.*;
class Solution {
    public List<String> fizzBuzz(int n) {
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0;i<n;i++)
        {
            if((i+1)%3 == 0 && (i+1)%5 != 0)
            {
                list.add("Fizz");
            }
            if((i+1)%3 != 0 && (i+1)%5 == 0)
            {
                list.add("Buzz");
            }
            if((i+1)%3 != 0 && (i+1)%5 != 0)
            {
                list.add(Integer.toString(i+1));
            }
            else if((i+1)%3 == 0 && (i+1)%5 == 0)
            {
                list.add("FizzBuzz");
            }
        }
        return list;
    }
}
