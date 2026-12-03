class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int current = 0;
        int time = requests[0];
        for(int i = 0;i<requests.length-1;i++)
        {
            time = time + Math.abs((requests[i+1] - requests[i]));
        }
        return time;
    }
}
