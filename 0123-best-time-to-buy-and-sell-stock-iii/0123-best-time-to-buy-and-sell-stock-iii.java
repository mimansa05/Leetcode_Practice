class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int buy=1;
        int cap=2;
        int dp[][][]=new int[n][buy+1][cap+1];
        for(int y[][]:dp)
        {
            for(int x[]:y)
            {
                Arrays.fill(x,-1);
            }
        }
        return solve(0,prices,1,2,dp);
    }
    int solve(int ind,int[] prices,int buy,int cap,int dp[][][])
    {
        int profit=0;
        if(ind==prices.length) return 0;
        if(dp[ind][buy][cap]!=-1) return dp[ind][buy][cap];
        if(buy==1)
        {
            if(cap>0){
            int take=-prices[ind]+solve(ind+1,prices,0,cap,dp);
            int no=solve(ind+1,prices,1,cap,dp);
            profit=Math.max(take,no);
            }
        }
        else
        {
            if(cap>=0)
            {
            
                int take=prices[ind]+solve(ind+1,prices,1,cap-1,dp);
                int no=solve(ind+1,prices,0,cap,dp);
                profit=Math.max(take,no);
            }
        }
        return dp[ind][buy][cap]=profit;
    }
}