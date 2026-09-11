class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left_pointer =  numbers[0];
        int right_pointer = numbers[numbers.length-1];
        int left_pointer1 = 0;
        int right_pointer1 = numbers.length-1;
        int arr[] = new int[2];
        while(left_pointer1<right_pointer1)
        {
            int sum = left_pointer + right_pointer;

            if(sum == target)
            {
                arr[0] = ++left_pointer1;
                arr[1] = ++right_pointer1;
                return arr;
            }

            if(sum<target)
            {
                left_pointer = numbers[++left_pointer1];
            }

            else
            {
                right_pointer = numbers[--right_pointer1];
            }
        }

        return new int [0];
        
    }
}
