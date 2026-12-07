class Solution {

    int recur(int i, int[] nums, int[] dp)
    {
        // IO.println(i);
        if(i == nums.length-1)return 0;
        if(i >= nums.length)return (int)1e7;
        if(dp[i] != -1)return dp[i];

        int ans = 1;
        int nextMin = (int)1e7;

        for(int j=1; j<=nums[i]; j++)
        {
            nextMin = Math.min(nextMin, recur(i+j, nums, dp));
        }

        // IO.println(i + " " + nextMin);
        return dp[i] = ans + nextMin;
    }
    public int jump(int[] nums) {

        int[] dp = new int[10001];
        for(int i=0; i<10001; i++)dp[i] = -1;

        return recur(0, nums, dp);
    }
}