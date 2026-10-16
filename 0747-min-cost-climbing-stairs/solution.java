class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int min_cost[] = new int[cost.length];
        min_cost[0] = cost[0];
        min_cost[1] = cost[1];

        for(int i = 2;i<cost.length;i++)
        {
            min_cost[i] = Math.min(min_cost[i-1],min_cost[i-2]) + cost[i];//Minimum of the two minimum paths taken to reach that point plus the cost to be paid at that point
        }
        return Math.min(min_cost[cost.length-1],min_cost[cost.length-2]);//Minimum of the two lowest priced paths

        
    }
}
