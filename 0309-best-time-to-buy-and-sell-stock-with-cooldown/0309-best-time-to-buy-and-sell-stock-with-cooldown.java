class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][]=new int[n+1][2];
        for(int x[]:dp)
        {
            Arrays.fill(x,-1);
        }
        return solve(0,prices,n,1,dp);
    }
    int solve(int ind,int[] prices,int n,int buy,int dp[][])
    {
        if(ind>=n) return 0;
        int profit=0;
        if(dp[ind][buy]!=-1) return dp[ind][buy];
            if(buy==1)
            {
                int take=-prices[ind]+solve(ind+1,prices,n,0,dp);
                int no=solve(ind+1,prices,n,1,dp);
                profit=Math.max(take,no);
            }
            else
            {
                int take=prices[ind]+solve(ind+2,prices,n,1,dp);
                int no=solve(ind+1,prices,n,0,dp);
                profit=Math.max(take,no);
            }
        return dp[ind][buy]=profit;
    }
}