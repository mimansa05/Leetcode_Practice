class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][][]=new int[n+1][2][3];
       /** dp[n][buy][cap]=0;
        for(int ind=0;ind<n;ind++)
        {
            dp[ind][buy][0]=0;
        }*/
        for(int ind=n-1;ind>=0;ind--)
        {
            for(int buy=0;buy<=1;buy++)
            {
                for(int cap=2;cap>0;cap--)
                {
                    int profit=0;
                    if(buy==1){
                    int take=-prices[ind]+dp[ind+1][0][cap];
                    int no=dp[ind+1][1][cap];
                    profit=Math.max(take,no);
                    }
                    else
                    {
                        int take=prices[ind]+dp[ind+1][1][cap-1];
                        int no=dp[ind+1][0][cap];
                        profit=Math.max(take,no);
                    }
                    dp[ind][buy][cap]=profit;
                }
            }
        }
        return dp[0][1][2];
    }
}









       /** for(int y[][]:dp)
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
    }*/