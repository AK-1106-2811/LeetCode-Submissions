import java.util.*;
class Solution {
    public int equalPairs(int[][] grid) {
        ArrayList<ArrayList<Integer>> list_1 = new ArrayList<>();
        ArrayList<ArrayList<Integer>> list_2 = new ArrayList<>();
        int counter = 0;
        for(int i = 0;i<grid.length;i++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            for(int j =  0;j<grid.length;j++)
            {
                list.add(grid[i][j]);
            }
            list_1.add(list);
        }
        for(int i = 0;i<grid.length;i++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            for(int j =  0;j<grid.length;j++)
            {
                list.add(grid[j][i]);
            }
            list_2.add(list);
        }
        for(int i = 0;i<list_1.size();i++)
        {
            for(int j = 0;j<list_2.size();j++)
            {
                if(list_1.get(i).equals(list_2.get(j)))
                {
                    counter++;
                }
            }
        }
        return counter;

    }
}