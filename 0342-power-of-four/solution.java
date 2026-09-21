class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0)
        {
            return false;
        }
        if(n==1 || n==4)
        {
            return true;
        }while(n%4==0) 
        {
            n = n/4;
            if(n==4)
            {
                return true;
            }
            
        }
        return false;
    }
}
