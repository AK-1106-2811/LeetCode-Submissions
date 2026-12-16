class Solution {
    public static int extract(int n)
    {
        int product = 1;
        while(n>0)
        {
            product = product*(n%10);
            n=n/10;
        }
        return product;
    }
    public int smallestNumber(int n, int t) {
        while(true){
        if(extract(n)%t==0)
        {
            return n;
        }
        n++;
        }

    }
}
