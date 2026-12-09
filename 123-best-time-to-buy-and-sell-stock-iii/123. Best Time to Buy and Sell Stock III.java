import java.util.*;
import java.io.*;

class Solution {

    public int recur(int i, int bought, int[] prices, int completed, int[][][] dp) {
        if (i >= prices.length)
            return 0;
        if (completed == 2)
            return 0;

        if(dp[i][bought][completed] != -1)return dp[i][bought][completed];

        int buy = 0;
        int sell = 0;

        if (bought == 1) {
            sell = Math.max(prices[i] + recur(i + 1, 0, prices, completed + 1, dp),
                    recur(i + 1, 1, prices, completed, dp));
        }
        else 
        {
            buy = Math.max(recur(i + 1, 1, prices, completed, dp) - prices[i],
            recur(i + 1, 0, prices, completed, dp)); 
        }

        return dp[i][bought][completed] = Math.max(buy, sell);
    }

    public int maxProfit(int[] prices) {
        int[][][] dp = new int[100001][2][3];

        for(int i=0; i<100001; i++)
        {
            for(int j=0; j<2; j++)
            {
                for(int k=0; k<3; k++)
                {
                    dp[i][j][k] = -1;
                }
            }
        }

        return recur(0, 0, prices, 0, dp);

    }
}
