import java.util.*;
class Solution {
    public static int counter(int n)
    {
        int count = 0;
        while(n>0)
        {
            n=n/10;
            count++;
        }
        return count;
    }
    public static int maximumSwap(int num) {
        int len = counter(num);
        int copy = num;
        int arr[] = new int[len];
        int arr1[] = new int[len];
        int holder_number = 0;
        int holder_index = 0;
        int holder_number_max = 0;
        int check = 0;
        int j = 0;
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        for(int i = 0;i<len;i++)
        {
            list.add(num%10);
            list1.add(num%10);
            num = num/10;
        }
        Collections.reverse(list);
        list1.sort(Collections.reverseOrder());
        for(int i = 0;i<len;i++)
        {
            arr[i] = list.get(i);
            arr1[i] = list1.get(i);
        }
        for(int i = 0;i<len;i++)
        {
            if(arr1[i]!=arr[i])
            {
                holder_number = arr[i];
                holder_number_max = arr1[i];
                holder_index = i;
                arr[i] = arr1[i];
                check++;
                break;
            }
        }
        if(check>0)
        {
        for(int i = len-1;i>0;i--)
        {
            if(arr[i] == holder_number_max)
            {
                arr[i] = holder_number;
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<len;i++)
        {
            sb.append(Integer.toString(arr[i]));
        }
        int num1 = Integer.valueOf(sb.toString());
        return num1;
        }
        else
            return copy;
        
    }
}
