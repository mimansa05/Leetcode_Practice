class Solution {
    public int coinChange(int[] coins, int amount) {
        //fractional knapsack
        //trying out all combo like in dp
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int sum=0;sum<=amount;sum++)
        {
            if(sum%coins[0]==0)
            {
                dp[0][sum]=sum/coins[0];
            }
            else dp[0][sum]=(int)1e9;
        }
        for(int ind=1;ind<n;ind++)
        {
            for(int sum=0;sum<=amount;sum++)
            {
                int nt=dp[ind-1][sum];
                int take=(int)1e9;
                if(coins[ind]<=sum)
                {
                  take=1+dp[ind][sum-coins[ind]];
                }
                dp[ind][sum]=Math.min(take,nt);
            }
        }
        int ans=dp[n-1][amount];
        return ans>=(int)1e9?-1:ans;
    }
}
 /**int[][] dp=new int[n][amount+1];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        int ans=solve(n-1,amount,coins,dp);
        return ans>=(int)1e9?-1:ans;
    int solve(int ind,int amt,int coins[],int dp[][])
    {
        if(ind==0)
        {
            {
                if(amt%coins[0]==0) return amt/coins[0];
                return (int)1e9;
            }
        }
        if(dp[ind][amt]!=-1) return dp[ind][amt];
        //int nt=(int)-1e9;
        int nt=solve(ind-1,amt,coins,dp);
        int take=(int)1e9;
        if(coins[ind]<=amt)
        {
            take=1+solve(ind,amt-coins[ind],coins,dp);
        }
        return dp[ind][amt]=Math.min(take,nt);
    }
}*/