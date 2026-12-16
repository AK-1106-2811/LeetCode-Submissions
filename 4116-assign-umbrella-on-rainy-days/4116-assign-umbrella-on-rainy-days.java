class Solution {
    public String[] assignUmbrella(int[] rain) {
        String arr[] = new String[rain.length];
        int alice = 0;
        int bob = 0;
        
        for(int i = 0;i<rain.length-1;i++)
        {
            if(rain[i] + rain[i+1] == 2)
            {
                if(bob>=alice)
                {
                arr[i] = "Alice";
                alice++;
                }
                else if(alice>bob)
                {
                    arr[i] = "Bob";
                    bob++;
                }
            }
            else if(rain[i] == 1 && rain[i+1] == 0 )
            {
                arr[i] = "Bob";
                bob++;
            }
            
            else if(rain[i] == 0)
            {
                arr[i] = "None";
            }
        }
        if(rain[rain.length-1] == 0)
        {
            arr[rain.length-1] = "None";
        }
        else
        {
            arr[rain.length-1] = "Bob";
            bob++;
        }
        return arr;
    }
}
