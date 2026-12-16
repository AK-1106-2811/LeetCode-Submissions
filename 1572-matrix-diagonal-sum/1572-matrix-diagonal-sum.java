import java.util.*;
class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int j = 0;
        for(int i = 0;i<mat.length;i++)
        {
            sum = sum + mat[i][i];
            sum = sum + mat[i][mat.length-1-i];
            if(i % 2 != 0)
            {
            j++;
            }
        }
        if(mat.length % 2 == 0)
        {
        return sum;
        }
        return sum - mat[j][j];
    }
}
