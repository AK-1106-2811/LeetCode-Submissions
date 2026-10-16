import java.util.*;
class Solution {
    HashMap<Integer,Integer> map = new HashMap<>();
    public int tribonacci(int n) {
        /* int arr[] = new int[n];
        arr[0] = 0;
        arr[1] = 1;
        arr[2] = 1;
        if(n == 0)
        {
            return 0;
        }
        if(n>0 && n<3)
        {
            return 1;
        }
        if(n == 3)
        {
            return 2;
        }
        for(int i = 3;i<n;i++)
        {
            arr[i] = arr[i-1]+arr[i-2]+arr[i-3];
        }
        return arr[n-1];  */
        if(n == 0)
        {
            return 0;
        }
        if(n == 1)
        {
            return 1;
        }
        if(n == 2)
        {
            return 1;
        }
        if(map.containsKey(n))
        {
            return map.get(n);
        }
        map.put(n,tribonacci(n-3)+tribonacci(n-2)+tribonacci(n-1));
        return tribonacci(n-3)+tribonacci(n-2)+tribonacci(n-1);


    }
}
