class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int[] x:dp)
        {
            Arrays.fill(x,-1);
        }
        return solve(n-1,coins,amount,dp);
    }
    int solve(int ind,int[] coins,int amt,int dp[][])
    {
        if(ind==0)
        {
            return amt % coins[ind]==0? 1:0;
        }
        if(dp[ind][amt]!=-1) return dp[ind][amt];
        int no=solve(ind-1,coins,amt,dp);
        int take=0;
        if(coins[ind]<=amt) take=solve(ind,coins,amt-coins[ind],dp);
        return dp[ind][amt]=(take+ no);
    }
}