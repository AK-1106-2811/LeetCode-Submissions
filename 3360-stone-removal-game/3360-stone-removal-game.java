class Solution {
    public boolean canAliceWin(int n) {
        if(n<10)
        {
            return false;
        }
        if(n < 19)
        {
            return true;
        }
        int counter = 10;
        n = n - counter;
        counter--;
        int alice = 1;
        int bob = 0;
        while(n >= counter)
        {
            n = n - counter;
            if(bob < alice)
            {
                bob++;
            }
            else
            {
                alice++;
            }
            if(n < counter-1 && alice > bob )
            {
                return true;
            }
            else if(n < counter-1 && alice == bob )
            {
                return false;
            }
            counter--;
        }
        return false;
    }
}
