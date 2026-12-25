class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int dp[][]=new int[n][n+1];
        for(int[] x: dp)
        {
            Arrays.fill(x,-1);
        }
        return solve(0,-1,nums,n,dp);
    }
    int solve(int ind,int prev,int[] nums,int n,int[][] dp)
    {
        if(ind==n) return 0;
        if(dp[ind][prev+1]!=-1) return dp[ind][prev+1];
        int no=solve(ind+1,prev,nums,n,dp);
        int take=0;
        if(prev==-1 || nums[ind]>nums[prev])
        {
            take=1+solve(ind+1,ind,nums,n,dp);
        }
        return dp[ind][prev+1]=Math.max(no,take);
    }
}