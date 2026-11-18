class Solution {
    public int minChanges(String s) {
        int counter = 0;
        int change_counter = 0;
        char arr[] = s.toCharArray();
        for(int i = 0;i<s.length()-1;i++)
        {
            while(i+1 < s.length() && arr[i] == (arr[i+1]) )
            {
                counter++;
                i++;
            }
            if(i+1 < s.length() == false)
            {
                break;
            }
            if(!(arr[i] == (arr[i+1])))
            {
                if(counter % 2 == 0)
                {
                    int shift = (arr[i+1] - '0') ^ 1;
                    arr[i+1] = (char)shift;
                    i++;
                    change_counter++;
                }
            }
            counter = 0;
        }
        return change_counter;
    }
}
